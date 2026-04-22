import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KnightTest {
    private static Square sq(String s) { return Square.of(s); }

    @Test void acceptsAllEightLShapes() {
        Board b = Board.empty();
        Knight n = new Knight(Color.WHITE);
        b.set(sq("d4"), n);
        String[] targets = {"e6", "f5", "f3", "e2", "c2", "b3", "b5", "c6"};
        for (String t : targets) {
            assertTrue(n.canMove(b, sq("d4"), sq(t)), "expected legal: d4 -> " + t);
        }
    }

    @Test void rejectsNonLShapes() {
        Board b = Board.empty();
        Knight n = new Knight(Color.WHITE);
        b.set(sq("d4"), n);
        assertFalse(n.canMove(b, sq("d4"), sq("d5")));
        assertFalse(n.canMove(b, sq("d4"), sq("e5")));
        assertFalse(n.canMove(b, sq("d4"), sq("d6")));
        assertFalse(n.canMove(b, sq("d4"), sq("f6")));
    }

    @Test void jumpsOverBlockingPieces() {
        Board b = Board.initial();
        Knight n = (Knight) b.at(sq("g1"));
        assertNotNull(n);
        // starting square has pawns blocking everywhere except knight hops
        assertTrue(n.canMove(b, sq("g1"), sq("f3")));
        assertTrue(n.canMove(b, sq("g1"), sq("h3")));
    }

    @Test void cannotCaptureOwnPiece() {
        Board b = Board.empty();
        Knight n = new Knight(Color.WHITE);
        b.set(sq("d4"), n);
        b.set(sq("e6"), new Pawn(Color.WHITE));
        assertFalse(n.canMove(b, sq("d4"), sq("e6")));
    }

    @Test void canCaptureEnemyPiece() {
        Board b = Board.empty();
        Knight n = new Knight(Color.WHITE);
        b.set(sq("d4"), n);
        b.set(sq("e6"), new Pawn(Color.BLACK));
        assertTrue(n.canMove(b, sq("d4"), sq("e6")));
    }
}
