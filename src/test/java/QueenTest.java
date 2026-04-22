import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QueenTest {
    private static Square sq(String s) { return Square.of(s); }

    @Test void movesLikeARook() {
        Board b = Board.empty();
        Queen q = new Queen(Color.WHITE);
        b.set(sq("d4"), q);
        assertTrue(q.canMove(b, sq("d4"), sq("d8")));
        assertTrue(q.canMove(b, sq("d4"), sq("a4")));
    }

    @Test void movesLikeABishop() {
        Board b = Board.empty();
        Queen q = new Queen(Color.WHITE);
        b.set(sq("d4"), q);
        assertTrue(q.canMove(b, sq("d4"), sq("h8")));
        assertTrue(q.canMove(b, sq("d4"), sq("a7")));
    }

    @Test void rejectsKnightLShape() {
        Board b = Board.empty();
        Queen q = new Queen(Color.WHITE);
        b.set(sq("d4"), q);
        assertFalse(q.canMove(b, sq("d4"), sq("e6")));
        assertFalse(q.canMove(b, sq("d4"), sq("f5")));
    }

    @Test void blockedByPieces() {
        Board b = Board.empty();
        Queen q = new Queen(Color.WHITE);
        b.set(sq("d4"), q);
        b.set(sq("d6"), new Pawn(Color.BLACK));
        b.set(sq("f6"), new Pawn(Color.WHITE));
        assertFalse(q.canMove(b, sq("d4"), sq("d8")));
        assertFalse(q.canMove(b, sq("d4"), sq("h8")));
    }
}
