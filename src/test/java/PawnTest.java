import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pawn rules: forward 1, forward 2 from start, diagonal captures,
 *  no sideways or backward moves, and blocking. */
class PawnTest {

    private static Square sq(String s) { return Square.of(s); }

    @Test void oneSquareForwardFromStart() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e2"), p);
        assertTrue(p.canMove(b, sq("e2"), sq("e3")));
    }

    @Test void twoSquaresForwardFromStart() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e2"), p);
        assertTrue(p.canMove(b, sq("e2"), sq("e4")));
    }

    @Test void cannotMoveTwoFromNonStart() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e3"), p);
        assertFalse(p.canMove(b, sq("e3"), sq("e5")));
    }

    @Test void cannotMoveBackwards() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e4"), p);
        assertFalse(p.canMove(b, sq("e4"), sq("e3")));
    }

    @Test void cannotMoveSideways() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e4"), p);
        assertFalse(p.canMove(b, sq("e4"), sq("d4")));
    }

    @Test void blockedByPieceDirectlyAhead() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e2"), p);
        b.set(sq("e3"), new Pawn(Color.BLACK));
        assertFalse(p.canMove(b, sq("e2"), sq("e3")));
        assertFalse(p.canMove(b, sq("e2"), sq("e4")));
    }

    @Test void diagonalCaptureOfEnemy() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e4"), p);
        b.set(sq("d5"), new Pawn(Color.BLACK));
        assertTrue(p.canMove(b, sq("e4"), sq("d5")));
    }

    @Test void cannotCaptureOwnPiece() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e4"), p);
        b.set(sq("d5"), new Pawn(Color.WHITE));
        assertFalse(p.canMove(b, sq("e4"), sq("d5")));
    }

    @Test void cannotMoveDiagonallyWithoutCapture() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.WHITE);
        b.set(sq("e4"), p);
        assertFalse(p.canMove(b, sq("e4"), sq("d5")));
    }

    @Test void blackPawnMovesDownward() {
        Board b = Board.empty();
        Pawn p = new Pawn(Color.BLACK);
        b.set(sq("e7"), p);
        assertTrue(p.canMove(b, sq("e7"), sq("e6")));
        assertTrue(p.canMove(b, sq("e7"), sq("e5")));
        assertFalse(p.canMove(b, sq("e7"), sq("e8")));
    }
}
