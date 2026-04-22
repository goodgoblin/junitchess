/** Pawns are the only piece whose move rule is asymmetric in color. */
public class Pawn extends Piece {
    public Pawn(Color color) { super(color); }

    @Override public char glyph() { return 'P'; }

    @Override public boolean canMove(Board b, Square from, Square to) {
        if (!to.onBoard()) return false;
        int dir = (color == Color.WHITE) ? 1 : -1;
        int startRank = (color == Color.WHITE) ? 1 : 6;
        int df = to.file - from.file;
        int dr = to.rank - from.rank;

        // one square forward, must be empty
        if (df == 0 && dr == dir && b.at(to) == null) return true;

        // two squares forward from start, both squares empty
        if (df == 0 && dr == 2 * dir && from.rank == startRank
                && b.at(to) == null
                && b.at(new Square(from.file, from.rank + dir)) == null) {
            return true;
        }

        // diagonal capture, must land on an enemy piece
        if (Math.abs(df) == 1 && dr == dir) {
            Piece target = b.at(to);
            return target != null && target.color() != color;
        }

        return false;
    }
}
