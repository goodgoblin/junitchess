import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** King rules: one-square moves, plus the three castling-safety conditions. */
class KingTest {
    private static Square sq(String s) { return Square.of(s); }

    @Test void movesOneSquareInAnyDirection() {
        Board b = Board.empty();
        King k = new King(Color.WHITE);
        b.set(sq("e4"), k);
        String[] neighbors = {"d3", "d4", "d5", "e3", "e5", "f3", "f4", "f5"};
        for (String n : neighbors) {
            assertTrue(k.canMove(b, sq("e4"), sq(n)), "expected: e4 -> " + n);
        }
    }

    @Test void cannotMoveTwoSquaresNormally() {
        Board b = Board.empty();
        King k = new King(Color.WHITE);
        b.set(sq("e4"), k);
        assertFalse(k.canMove(b, sq("e4"), sq("e6")));
        assertFalse(k.canMove(b, sq("e4"), sq("c4")));
    }

    /** Stage a clean castling position: kings, rooks, and nothing between. */
    private static Board castleReady() {
        Board b = Board.empty();
        b.set(sq("e1"), new King(Color.WHITE));
        b.set(sq("a1"), new Rook(Color.WHITE));
        b.set(sq("h1"), new Rook(Color.WHITE));
        b.set(sq("e8"), new King(Color.BLACK));
        return b;
    }

    @Test void kingsideCastleLegal() {
        Board b = castleReady();
        King k = (King) b.at(sq("e1"));
        assertTrue(k.canMove(b, sq("e1"), sq("g1")));
    }

    @Test void queensideCastleLegal() {
        Board b = castleReady();
        King k = (King) b.at(sq("e1"));
        assertTrue(k.canMove(b, sq("e1"), sq("c1")));
    }

    @Test void cannotCastleIfKingHasMoved() {
        Board b = castleReady();
        King k = (King) b.at(sq("e1"));
        k.markMoved();
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
        assertFalse(k.canMove(b, sq("e1"), sq("c1")));
    }

    @Test void cannotCastleIfRookHasMoved() {
        Board b = castleReady();
        King k = (King) b.at(sq("e1"));
        ((Rook) b.at(sq("h1"))).markMoved();
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
        assertTrue(k.canMove(b, sq("e1"), sq("c1")));
    }

    @Test void cannotCastleThroughOccupiedSquare() {
        Board b = castleReady();
        b.set(sq("f1"), new Bishop(Color.WHITE));
        King k = (King) b.at(sq("e1"));
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
    }

    @Test void cannotCastleWhileInCheck() {
        Board b = castleReady();
        b.set(sq("e5"), new Rook(Color.BLACK));
        King k = (King) b.at(sq("e1"));
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
    }

    @Test void cannotCastleThroughAttackedSquare() {
        Board b = castleReady();
        // black rook attacks f1, which the king would pass through kingside
        b.set(sq("f5"), new Rook(Color.BLACK));
        King k = (King) b.at(sq("e1"));
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
    }

    @Test void cannotCastleIntoCheck() {
        Board b = castleReady();
        // black rook attacks g1, the king's landing square
        b.set(sq("g5"), new Rook(Color.BLACK));
        King k = (King) b.at(sq("e1"));
        assertFalse(k.canMove(b, sq("e1"), sq("g1")));
    }
}
