import java.util.Scanner;

/** Command-line entry point. Moves are entered as "e2 e4".
 *  Everything interesting lives in Board / Piece; this is just I/O. */
public class ChessGame {
    public static void main(String[] args) {
        Board board = Board.initial();
        Scanner sc = new Scanner(System.in);
        System.out.println("junitchess - enter moves like 'e2 e4'. 'quit' exits.");
        while (true) {
            System.out.print(GameStatus.render(board));
            Color t = board.turn();
            if (GameStatus.isCheckmate(board, t)) {
                System.out.println("Checkmate. " + t.opposite() + " wins.");
                return;
            }
            if (GameStatus.isStalemate(board, t)) {
                System.out.println("Stalemate. Draw.");
                return;
            }
            if (board.inCheck(t)) System.out.println(t + " is in check.");
            System.out.print(t + " to move > ");
            if (!sc.hasNextLine()) return;
            String line = sc.nextLine().trim();
            if (line.equals("quit") || line.equals("exit")) return;
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Format: e2 e4");
                continue;
            }
            try {
                Square from = Square.of(parts[0]);
                Square to = Square.of(parts[1]);
                if (!board.makeMove(from, to)) {
                    System.out.println("Illegal move.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
