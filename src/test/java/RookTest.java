import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RookTest {
    private static Square sq(String s) { return Square.of(s); }

    @Test void movesHorizontallyAndVerticallyOnEmptyBoard() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        assertTrue(r.canMove(b, sq("d4"), sq("d8")));
        assertTrue(r.canMove(b, sq("d4"), sq("d1")));
        assertTrue(r.canMove(b, sq("d4"), sq("a4")));
        assertTrue(r.canMove(b, sq("d4"), sq("h4")));
    }

    @Test void cannotMoveDiagonally() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        assertFalse(r.canMove(b, sq("d4"), sq("e5")));
        assertFalse(r.canMove(b, sq("d4"), sq("h8")));
    }

    @Test void blockedByFriendlyPiece() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        b.set(sq("d6"), new Pawn(Color.WHITE));
        assertFalse(r.canMove(b, sq("d4"), sq("d7")));
        assertFalse(r.canMove(b, sq("d4"), sq("d6")));
    }

    @Test void cannotJumpOverEnemyPiece() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        b.set(sq("d6"), new Pawn(Color.BLACK));
        assertFalse(r.canMove(b, sq("d4"), sq("d7")));
    }

    @Test void canCaptureEnemyPiece() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        b.set(sq("d6"), new Pawn(Color.BLACK));
        assertTrue(r.canMove(b, sq("d4"), sq("d6")));
    }

    @Test void cannotStayPut() {
        Board b = Board.empty();
        Rook r = new Rook(Color.WHITE);
        b.set(sq("d4"), r);
        assertFalse(r.canMove(b, sq("d4"), sq("d4")));
    }
}
