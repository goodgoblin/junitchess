/** The global state of a chess game.
 *
 *  Holds an 8x8 grid of pieces, whose turn it is, and the rule-checks that
 *  need more than one piece to evaluate: path clearing, attack maps, check,
 *  checkmate, and stalemate.
 *
 *  Pieces answer "is this a legal shape of move?" — the board answers
 *  "does this move leave MY king in check?" in {@link #isLegalMove}.
 */
public class Board {
    private final Piece[][] grid = new Piece[8][8];
    private Color turn = Color.WHITE;

    private Board() { }

    public static Board empty() { return new Board(); }

    public static Board initial() {
        Board b = new Board();
        for (int f = 0; f < 8; f++) {
            b.set(new Square(f, 1), new Pawn(Color.WHITE));
            b.set(new Square(f, 6), new Pawn(Color.BLACK));
        }
        int[] files = {0, 1, 2, 3, 4, 5, 6, 7};
        Piece[] white = {new Rook(Color.WHITE), new Knight(Color.WHITE),
                new Bishop(Color.WHITE), new Queen(Color.WHITE),
                new King(Color.WHITE), new Bishop(Color.WHITE),
                new Knight(Color.WHITE), new Rook(Color.WHITE)};
        Piece[] black = {new Rook(Color.BLACK), new Knight(Color.BLACK),
                new Bishop(Color.BLACK), new Queen(Color.BLACK),
                new King(Color.BLACK), new Bishop(Color.BLACK),
                new Knight(Color.BLACK), new Rook(Color.BLACK)};
        for (int i = 0; i < 8; i++) {
            b.set(new Square(files[i], 0), white[i]);
            b.set(new Square(files[i], 7), black[i]);
        }
        return b;
    }

    public Piece at(Square s) {
        if (!s.onBoard()) return null;
        return grid[s.file][s.rank];
    }

    public void set(Square s, Piece p) { grid[s.file][s.rank] = p; }

    public Color turn() { return turn; }
    public void setTurn(Color c) { turn = c; }

    /** True if every square strictly between `from` and `to` is empty.
     *  Only meaningful when from and to lie on a rank, file, or diagonal. */
    public boolean pathClear(Square from, Square to) {
        int df = Integer.signum(to.file - from.file);
        int dr = Integer.signum(to.rank - from.rank);
        int f = from.file + df, r = from.rank + dr;
        while (f != to.file || r != to.rank) {
            if (grid[f][r] != null) return false;
            f += df; r += dr;
        }
        return true;
    }

    public Square findKing(Color c) {
        for (int f = 0; f < 8; f++)
            for (int r = 0; r < 8; r++) {
                Piece p = grid[f][r];
                if (p instanceof King && p.color() == c) return new Square(f, r);
            }
        return null;
    }

    /** True if any piece of color `by` attacks `sq`.
     *  Pawns and kings need special handling to avoid infinite recursion
     *  through King.canMove -> isAttacked. */
    public boolean isAttacked(Square sq, Color by) {
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                Piece p = grid[f][r];
                if (p == null || p.color() != by) continue;
                if (p instanceof Pawn) {
                    int dir = (p.color() == Color.WHITE) ? 1 : -1;
                    if (r + dir == sq.rank && Math.abs(f - sq.file) == 1) return true;
                } else if (p instanceof King) {
                    int adf = Math.abs(f - sq.file);
                    int adr = Math.abs(r - sq.rank);
                    if (adf <= 1 && adr <= 1 && (adf + adr) > 0) return true;
                } else {
                    if (p.canMove(this, new Square(f, r), sq)) return true;
                }
            }
        }
        return false;
    }

    public boolean inCheck(Color c) {
        Square k = findKing(c);
        return k != null && isAttacked(k, c.opposite());
    }

    /** Full legality: piece rule, correct side to move, and king safety. */
    public boolean isLegalMove(Square from, Square to) {
        Piece p = at(from);
        if (p == null || p.color() != turn) return false;
        if (!p.canMove(this, from, to)) return false;

        Piece captured = at(to);
        set(to, p);
        set(from, null);
        Square rFrom = null, rTo = null; Piece rook = null;
        if (p instanceof King && Math.abs(to.file - from.file) == 2) {
            int rookFile = (to.file > from.file) ? 7 : 0;
            int rookDest = (to.file > from.file) ? to.file - 1 : to.file + 1;
            rFrom = new Square(rookFile, from.rank);
            rTo = new Square(rookDest, from.rank);
            rook = at(rFrom);
            set(rTo, rook);
            set(rFrom, null);
        }
        boolean ok = !inCheck(p.color());
        set(from, p); set(to, captured);
        if (rook != null) { set(rFrom, rook); set(rTo, null); }
        return ok;
    }

    public boolean makeMove(Square from, Square to) {
        if (!isLegalMove(from, to)) return false;
        Piece p = at(from);
        if (p instanceof King && Math.abs(to.file - from.file) == 2) {
            int rookFile = (to.file > from.file) ? 7 : 0;
            int rookDest = (to.file > from.file) ? to.file - 1 : to.file + 1;
            Piece rook = at(new Square(rookFile, from.rank));
            set(new Square(rookDest, from.rank), rook);
            set(new Square(rookFile, from.rank), null);
            rook.markMoved();
        }
        // auto-promotion to queen
        if (p instanceof Pawn && (to.rank == 0 || to.rank == 7)) {
            Queen q = new Queen(p.color());
            q.markMoved();
            set(to, q);
        } else {
            set(to, p);
        }
        set(from, null);
        p.markMoved();
        turn = turn.opposite();
        return true;
    }
}
