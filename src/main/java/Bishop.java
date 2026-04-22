public class Bishop extends Piece {
    public Bishop(Color color) { super(color); }

    @Override public char glyph() { return 'B'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard() || from.equals(to)) return false;
        int df = Math.abs(to.file - from.file);
        int dr = Math.abs(to.rank - from.rank);
        if (df != dr) return false;
        if (!b.pathClear(from, to)) return false;
        Piece target = b.at(to);
        return target == null || target.color() != color;
    }
}
