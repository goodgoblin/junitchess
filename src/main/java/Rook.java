public class Rook extends Piece {
    public Rook(Color color) { super(color); }

    @Override public char glyph() { return 'R'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard() || from.equals(to)) return false;
        if (from.file != to.file && from.rank != to.rank) return false;
        if (!b.pathClear(from, to)) return false;
        Piece target = b.at(to);
        return target == null || target.color() != color;
    }
}
