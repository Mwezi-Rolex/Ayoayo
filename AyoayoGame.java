import java.util.Scanner;

public class AyoayoGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AyoayoModel game = new AyoayoModel(4); // Initialize with 4 stones per pit

        while (!game.isGameOver()) {
            game.displayBoard();
            System.out.println("Player " + game.currentPlayer + "'s turn. Choose a pit (0-5): ");
            int pitNumber = scanner.nextInt();
            if (!game.makeMove(pitNumber)) {
                System.out.println("Invalid move. Try again.");
            }
        }

        game.displayBoard();
        game.declareWinner();
        scanner.close();
    }
}