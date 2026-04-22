import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Integration tests: pieces + board + game status working together.
 *  Covers fool's mate, scholar's mate, stalemate, pins, and castling as
 *  a full move (not just canMove). */
class BoardTest {
    private static Square sq(String s) { return Square.of(s); }

    private static void play(Board b, String... moves) {
        for (String m : moves) {
            String[] p = m.split(" ");
            assertTrue(b.makeMove(sq(p[0]), sq(p[1])),
                    "expected legal: " + m + "\n" + GameStatus.render(b));
        }
    }

    @Test void initialPositionHasAllPieces() {
        Board b = Board.initial();
        assertEquals('R', b.at(sq("a1")).glyph());
        assertEquals('K', b.at(sq("e1")).glyph());
        assertEquals('Q', b.at(sq("d1")).glyph());
        assertEquals(Color.WHITE, b.at(sq("e2")).color());
        assertEquals(Color.BLACK, b.at(sq("e7")).color());
        assertNull(b.at(sq("e4")));
    }

    @Test void foolsMateIsCheckmate() {
        Board b = Board.initial();
        // 1. f3 e5  2. g4 Qh4#
        play(b, "f2 f3", "e7 e5", "g2 g4", "d8 h4");
        assertTrue(b.inCheck(Color.WHITE));
        assertTrue(GameStatus.isCheckmate(b, Color.WHITE));
    }

    @Test void scholarsMateIsCheckmate() {
        Board b = Board.initial();
        // 1. e4 e5  2. Bc4 Nc6  3. Qh5 Nf6??  4. Qxf7#
        play(b, "e2 e4", "e7 e5", "f1 c4", "b8 c6",
                "d1 h5", "g8 f6", "h5 f7");
        assertTrue(GameStatus.isCheckmate(b, Color.BLACK));
    }

    @Test void stalematePosition() {
        // Classic "black king in corner, white queen + king" stalemate.
        Board b = Board.empty();
        b.set(sq("a8"), new King(Color.BLACK));
        b.set(sq("c7"), new Queen(Color.WHITE));
        b.set(sq("c6"), new King(Color.WHITE));
        b.setTurn(Color.BLACK);
        assertFalse(b.inCheck(Color.BLACK));
        assertTrue(GameStatus.isStalemate(b, Color.BLACK));
    }

    @Test void cannotExposeOwnKingToCheck() {
        // White king on e1, white bishop pinned on e2 by black rook on e8.
        Board b = Board.empty();
        b.set(sq("e1"), new King(Color.WHITE));
        b.set(sq("e2"), new Bishop(Color.WHITE));
        b.set(sq("e8"), new Rook(Color.BLACK));
        b.set(sq("a8"), new King(Color.BLACK));
        // bishop's shape-move d3 is fine for the piece...
        assertTrue(b.at(sq("e2")).canMove(b, sq("e2"), sq("d3")));
        // ...but it's illegal because it exposes the king.
        assertFalse(b.isLegalMove(sq("e2"), sq("d3")));
    }

    @Test void kingsideCastleMovesRookToo() {
        Board b = Board.empty();
        b.set(sq("e1"), new King(Color.WHITE));
        b.set(sq("h1"), new Rook(Color.WHITE));
        b.set(sq("e8"), new King(Color.BLACK));
        assertTrue(b.makeMove(sq("e1"), sq("g1")));
        assertEquals('K', b.at(sq("g1")).glyph());
        assertEquals('R', b.at(sq("f1")).glyph());
        assertNull(b.at(sq("e1")));
        assertNull(b.at(sq("h1")));
    }

    @Test void queensideCastleMovesRookToo() {
        Board b = Board.empty();
        b.set(sq("e1"), new King(Color.WHITE));
        b.set(sq("a1"), new Rook(Color.WHITE));
        b.set(sq("e8"), new King(Color.BLACK));
        assertTrue(b.makeMove(sq("e1"), sq("c1")));
        assertEquals('K', b.at(sq("c1")).glyph());
        assertEquals('R', b.at(sq("d1")).glyph());
        assertNull(b.at(sq("a1")));
    }

    @Test void turnAlternates() {
        Board b = Board.initial();
        assertEquals(Color.WHITE, b.turn());
        assertTrue(b.makeMove(sq("e2"), sq("e4")));
        assertEquals(Color.BLACK, b.turn());
        // white cannot move again out of turn
        assertFalse(b.isLegalMove(sq("d2"), sq("d4")));
    }

    @Test void pawnPromotesToQueenAtFarRank() {
        Board b = Board.empty();
        b.set(sq("e7"), new Pawn(Color.WHITE));
        b.set(sq("a1"), new King(Color.WHITE));
        b.set(sq("h8"), new King(Color.BLACK));
        assertTrue(b.makeMove(sq("e7"), sq("e8")));
        Piece promoted = b.at(sq("e8"));
        assertTrue(promoted instanceof Queen);
        assertEquals(Color.WHITE, promoted.color());
    }
}
