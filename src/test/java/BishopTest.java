import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {
    private static Square sq(String s) { return Square.of(s); }

    @Test void movesOnAllFourDiagonals() {
        Board b = Board.empty();
        Bishop bp = new Bishop(Color.WHITE);
        b.set(sq("d4"), bp);
        assertTrue(bp.canMove(b, sq("d4"), sq("a1")));
        assertTrue(bp.canMove(b, sq("d4"), sq("h8")));
        assertTrue(bp.canMove(b, sq("d4"), sq("a7")));
        assertTrue(bp.canMove(b, sq("d4"), sq("g1")));
    }

    @Test void rejectsStraightMoves() {
        Board b = Board.empty();
        Bishop bp = new Bishop(Color.WHITE);
        b.set(sq("d4"), bp);
        assertFalse(bp.canMove(b, sq("d4"), sq("d8")));
        assertFalse(bp.canMove(b, sq("d4"), sq("a4")));
    }

    @Test void blockedByPieceOnDiagonal() {
        Board b = Board.empty();
        Bishop bp = new Bishop(Color.WHITE);
        b.set(sq("d4"), bp);
        b.set(sq("f6"), new Pawn(Color.WHITE));
        assertFalse(bp.canMove(b, sq("d4"), sq("h8")));
    }

    @Test void canCaptureEnemyAtDiagonalEndpoint() {
        Board b = Board.empty();
        Bishop bp = new Bishop(Color.WHITE);
        b.set(sq("d4"), bp);
        b.set(sq("g7"), new Pawn(Color.BLACK));
        assertTrue(bp.canMove(b, sq("d4"), sq("g7")));
        assertFalse(bp.canMove(b, sq("d4"), sq("h8")));
    }
}
