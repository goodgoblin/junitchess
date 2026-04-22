/** The knight is the only piece that jumps; no path-clear check. */
public class Knight extends Piece {
    public Knight(Color color) { super(color); }

    @Override public char glyph() { return 'N'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard() || from.equals(to)) return false;
        int df = Math.abs(to.file - from.file);
        int dr = Math.abs(to.rank - from.rank);
        boolean lShape = (df == 1 && dr == 2) || (df == 2 && dr == 1);
        if (!lShape) return false;
        Piece target = b.at(to);
        return target == null || target.color() != color;
    }
}
