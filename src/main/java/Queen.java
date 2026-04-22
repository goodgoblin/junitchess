/** Queen moves are the union of rook and bishop moves. A nice place to
 *  show composition-over-inheritance: we could delegate, but it's clearer
 *  to just state the rule directly. */
public class Queen extends Piece {
    public Queen(Color color) { super(color); }

    @Override public char glyph() { return 'Q'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard() || from.equals(to)) return false;
        int df = to.file - from.file;
        int dr = to.rank - from.rank;
        boolean straight = (df == 0) ^ (dr == 0);
        boolean diagonal = (Math.abs(df) == Math.abs(dr)) && df != 0;
        if (!(straight || diagonal)) return false;
        if (!b.pathClear(from, to)) return false;
        Piece target = b.at(to);
        return target == null || target.color() != color;
    }
}
