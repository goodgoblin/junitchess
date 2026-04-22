/** King: one square in any direction, plus castling.
 *  The three castling-safety checks (not in check, doesn't pass through
 *  check, doesn't land in check) live here because they are king-specific. */
public class King extends Piece {
    public King(Color color) { super(color); }

    @Override public char glyph() { return 'K'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard() || from.equals(to)) return false;
        int df = to.file - from.file;
        int dr = to.rank - from.rank;
        int adf = Math.abs(df), adr = Math.abs(dr);

        // normal one-square move
        if (adf <= 1 && adr <= 1) {
            Piece target = b.at(to);
            return target == null || target.color() != color;
        }

        // castling: king moves exactly two files along its home rank
        if (dr == 0 && adf == 2 && !hasMoved) {
            int rookFile = (df > 0) ? 7 : 0;
            Piece rook = b.at(new Square(rookFile, from.rank));
            if (!(rook instanceof Rook) || rook.color() != color || rook.hasMoved()) {
                return false;
            }
            int step = Integer.signum(df);
            // squares strictly between king and rook must be empty
            for (int f = from.file + step; f != rookFile; f += step) {
                if (b.at(new Square(f, from.rank)) != null) return false;
            }
            // king must not be in, move through, or land in check
            Color enemy = color.opposite();
            if (b.isAttacked(from, enemy)) return false;
            Square pass = new Square(from.file + step, from.rank);
            if (b.isAttacked(pass, enemy)) return false;
            if (b.isAttacked(to, enemy)) return false;
            return true;
        }

        return false;
    }
}
