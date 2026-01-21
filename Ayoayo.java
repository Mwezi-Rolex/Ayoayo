/* Your implementation goes here. Ensure to include any citations or assumptions if any. */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ayoayo {
    private int[] board;
    private int player1Score;
    private int player2Score;
    private String player1Name;
    private String player2Name;
    private int currentPlayer;

    public Ayoayo() {
        board = new int[]{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4};
        player1Score = 0;
        player2Score = 0;
        currentPlayer = 1; // Player 1 starts
    }

    public void createPlayer(int playerNumber, String playerName) {
        if (playerNumber == 1) {
            player1Name = playerName;
        } else if (playerNumber == 2) {
            player2Name = playerName;
        }
    }

    public void printBoard() {
        System.out.println("  +---+---+---+---+---+---+");
        System.out.print("  |");
        for (int i = 11; i > 5; i--) {
            System.out.printf(" %d |", board[i]);
        }
        System.out.println("  <-- " + player2Name);
        System.out.println("  +---+---+---+---+---+---+   +");
        System.out.printf("     | %2d |", player2Score);
        System.out.println("\n  +---+---+---+---+---+---+   +");
        System.out.printf("     | %2d |", player1Score);
        System.out.println("\n  +---+---+---+---+---+---+");
        System.out.print("  |");
        for (int i = 0; i < 6; i++) {
            System.out.printf(" %d |", board[i]);
        }
        System.out.println("  <-- " + player1Name);
        System.out.println("  +---+---+---+---+---+---+");
    }

    public String returnWinner() {
        if (isGameOver()) {
            if (player1Score > player2Score) {
                return "Winner is player 1: " + player1Name;
            } else if (player2Score > player1Score) {
                return "Winner is player 2: " + player2Name;
            } else {
                return "It's a tie";
            }
        } else {
            return "Game has not ended";
        }
    }

    public List<Integer> playGame(int playerIndex, int pitIndex) {
        // Adjust pitIndex to match 0-indexed array
        pitIndex--; 

        if (isGameOver()) {
            return getCurrentBoardState(); // Return the final state of the board
        }

        if (pitIndex > 5 || pitIndex < 0) {
            System.out.println("Invalid number for pit index");
            return getCurrentBoardState();
        }

        if (playerIndex != currentPlayer) {
            System.out.println("It's not your turn!");
            return getCurrentBoardState();
        }

        makeMove(pitIndex);

        return getCurrentBoardState();
    }

    private void makeMove(int pitIndex) {
        int seeds = board[pitIndex];
        board[pitIndex] = 0;

        int currentPit = pitIndex;
        while (seeds > 0) {
            currentPit = (currentPit + 1) % 12;
            if ((currentPlayer == 1 && currentPit == 6) || (currentPlayer == 2 && currentPit == 12)) {
                continue; // Skip opponent's store
            }
            board[currentPit]++;
            seeds--;
        }

        // Check for special rules
        if (currentPit == (currentPlayer == 1 ? 6 : 0)) {
            System.out.println(player1Name + " take another turn");
            return; // Player takes another turn
        } else if (board[currentPit] == 1 && currentPlayer == 1 && currentPit < 6 && board[11 - currentPit] > 0) {
            player1Score += board[11 - currentPit] + 1;
            board[11 - currentPit] = 0;
            board[currentPit] = 0;
        } else if (board[currentPit] == 1 && currentPlayer == 2 && currentPit > 5 && board[11 - currentPit] > 0) {
            player2Score += board[11 - currentPit] + 1;
            board[11 - currentPit] = 0;
            board[currentPit] = 0;
        }

        currentPlayer = (currentPlayer == 1) ? 2 : 1;

        if (isGameOver()) {
            endGame();
        }
    }

    private boolean isGameOver() {
        boolean player1Empty = true;
        boolean player2Empty = true;
        for (int i = 0; i < 6; i++) {
            if (board[i] != 0) {
                player1Empty = false;
                break;
            }
        }
        for (int i = 6; i < 12; i++) {
            if (board[i] != 0) {
                player2Empty = false;
                break;
            }
        }
        return player1Empty || player2Empty;
    }

    private void endGame() {
        if (isGameOver()) {
            for (int i = 0; i < 6; i++) {
                if (board[i] > 0) {
                    player2Score += board[i];
                    board[i] = 0;
                }
            }
            for (int i = 6; i < 12; i++) {
                if (board[i] > 0) {
                    player1Score += board[i];
                    board[i] = 0;
                }
            }
        }
    }

    private List<Integer> getCurrentBoardState() {
        List<Integer> state = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            state.add(board[i]); 
        }
        state.add(player1Score);
        for (int i = 6; i < 12; i++) {
            state.add(board[i]);
        }
        state.add(player2Score);
        return state;
    }

    public static void main(String[] args) {
        Ayoayo game = new Ayoayo();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter player 1 name:");
        game.createPlayer(1, scanner.nextLine());
        System.out.println("Enter player 2 name:");
        game.createPlayer(2, scanner.nextLine());

        while (!game.isGameOver()) {
            game.printBoard();
            System.out.println(game.returnWinner());
            System.out.println("Player " + game.currentPlayer + ", enter pit index (1-6):");
            int pitIndex = scanner.nextInt();
            List<Integer> boardState = game.playGame(game.currentPlayer, pitIndex);
            System.out.println(boardState);
        }

        game.printBoard();
        System.out.println(game.returnWinner()); 
        scanner.close();
    }
}