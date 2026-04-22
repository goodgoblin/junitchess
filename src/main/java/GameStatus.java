/** Endgame detection and board rendering, kept off Board to keep that file
 *  short. Purely a helper: all the work is still delegated to Board. */
public final class GameStatus {
    private GameStatus() { }

    /** True if the side `c` has any legal reply on the current board. */
    public static boolean hasAnyLegalMove(Board b, Color c) {
        Color saved = b.turn();
        try {
            b.setTurn(c);
            for (int f = 0; f < 8; f++) {
                for (int r = 0; r < 8; r++) {
                    Piece p = b.at(new Square(f, r));
                    if (p == null || p.color() != c) continue;
                    Square from = new Square(f, r);
                    for (int tf = 0; tf < 8; tf++) {
                        for (int tr = 0; tr < 8; tr++) {
                            if (b.isLegalMove(from, new Square(tf, tr))) return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            b.setTurn(saved);
        }
    }

    public static boolean isCheckmate(Board b, Color c) {
        return b.inCheck(c) && !hasAnyLegalMove(b, c);
    }

    public static boolean isStalemate(Board b, Color c) {
        return !b.inCheck(c) && !hasAnyLegalMove(b, c);
    }

    /** Simple ASCII board for the CLI and for debugging tests. */
    public static String render(Board b) {
        StringBuilder sb = new StringBuilder();
        for (int r = 7; r >= 0; r--) {
            sb.append(r + 1).append(' ');
            for (int f = 0; f < 8; f++) {
                Piece p = b.at(new Square(f, r));
                if (p == null) {
                    sb.append(". ");
                } else {
                    char g = p.glyph();
                    sb.append(p.color() == Color.WHITE ? g : Character.toLowerCase(g));
                    sb.append(' ');
                }
            }
            sb.append('\n');
        }
        sb.append("  a b c d e f g h\n");
        return sb.toString();
    }
}
