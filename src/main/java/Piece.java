/** Abstract base for every chess piece.
 *
 *  Each subclass answers one question: "can I move from `from` to `to` on
 *  this board, ignoring whether the move would leave my own king in check?"
 *  The board layers the king-safety check on top of that in Board.isLegalMove.
 *
 *  This split is the point of the exercise: piece classes stay small and
 *  independently testable, and the global rules live on the board.
 */
public abstract class Piece {
    protected final Color color;
    protected boolean hasMoved = false;

    protected Piece(Color color) { this.color = color; }

    public Color color() { return color; }
    public boolean hasMoved() { return hasMoved; }
    public void markMoved() { hasMoved = true; }

    /** Piece-specific movement rule ("pseudo-legal"). */
    public abstract boolean canMove(Board board, Square from, Square to);

    /** Uppercase letter shown for this piece type: P, R, N, B, Q, K. */
    public abstract char glyph();

    /** Two-character label like "wK" or "bP". */
    public String symbol() {
        return (color == Color.WHITE ? "w" : "b") + glyph();
    }

    @Override public String toString() { return symbol(); }
}
