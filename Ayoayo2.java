import java.util.Scanner;

public class Ayoayo2 {
    public static void main(String[] args) {
        int[] binAmount = {4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 4, 0};
        boolean playing = true;
        boolean playerOne = true;
        int messageCode = 0;
        int giveAwayPile = -1;
        int lastRecipient = -1;
        int chosenBin = -1;

        Scanner scanner = new Scanner(System.in);

        while (playing) {
            String message = "";
            if (playerOne && messageCode == 0) {
                message = "Player 1's turn";
            } else if (!playerOne && messageCode == 0) {
                message = "Player 2's turn";
            } else if (playerOne && messageCode == -2) {
                message = "Invalid input. Please try again, Player 1.";
            } else if (!playerOne && messageCode == -2) {
                message = "Invalid input. Please try again, Player 2.";
            } else if (playerOne && messageCode == -1) {
                message = "You must choose a non-empty bin, Player 1.";
            } else if (!playerOne && messageCode == -1) {
                message = "You must choose a non-empty bin, Player 2.";
            }

            System.out.println();
            System.out.println(message);
            System.out.println();
            messageCode = 0;

            for (int i = 0; i < binAmount.length; i++) {
                if (binAmount[i] < 10) {
                    System.out.print(" " + binAmount[i] + " ");
                } else {
                    System.out.print(binAmount[i] + " ");
                }
            }
            System.out.println();

            if (!playerOne) {
                System.out.println("    a   b   c   d   e   f");
            }

            System.out.println("+----+----+----+----+----+----+----+----+");
            System.out.println("|    |" + binAmount[12] + "|" + binAmount[11] 
                    + "|" + binAmount[10] + "|" + binAmount[9] 
                    + "|" + binAmount[8] + "|" + binAmount[7] + "|    |");
            System.out.println("|" + binAmount[13] + "|----+----+----+----+----+----|" + binAmount[6] + "|");
            System.out.println("|    |" + binAmount[0] + "|" + binAmount[1] 
                    + "|" + binAmount[2] + "|" + binAmount[3] 
                    + "|" + binAmount[4] + "|" + binAmount[5] + "|    |");
            System.out.println("+----+----+----+----+----+----+----+----+");

            if (playerOne) {
                System.out.println("      f     e     d    c    b    a");
            }

            System.out.print("Enter a letter to choose a bin or enter 'q' to QUIT: ");
            String userInput = scanner.nextLine();

            if (userInput.equals("q")) {
                playing = false;
                chosenBin = 0;
            } else if (playerOne && userInput.equals("a")) {
                chosenBin = 5;
            } else if (playerOne && userInput.equals("b")) {
                chosenBin = 4;
            } else if (playerOne && userInput.equals("c")) {
                chosenBin = 3;
            } else if (playerOne && userInput.equals("d")) {
                chosenBin = 2;
            } else if (playerOne && userInput.equals("e")) {
                chosenBin = 1;
            } else if (playerOne && userInput.equals("f")) {
                chosenBin = 0;
            } else if (!playerOne && userInput.equals("a")) {
                chosenBin = 12;
            } else if (!playerOne && userInput.equals("b")) {
                chosenBin = 11;
            } else if (!playerOne && userInput.equals("c")) {
                chosenBin = 10;
            } else if (!playerOne && userInput.equals("d")) {
                chosenBin = 9;
            } else if (!playerOne && userInput.equals("e")) {
                chosenBin = 8;
            } else if (!playerOne && userInput.equals("f")) {
                chosenBin = 7;
            } else {
                chosenBin = -2;
                messageCode = -2; // invalid input
            }

            System.out.println("Chosen Bin: " + chosenBin);

            if (chosenBin == -2) {
                giveAwayPile = binAmount[chosenBin];
                binAmount[chosenBin] = 0;

                if (giveAwayPile <= 0) {
                    messageCode = -1; // empty bin was chosen
                }
            }

            System.out.println("GiveAwayPile: " + giveAwayPile);
            System.out.println("Bin Amounts: " + java.util.Arrays.toString(binAmount));

            int recipient = chosenBin + 1;

            while (giveAwayPile > 0) {
                if (playerOne && recipient == 13) {
                    recipient = 0;
                }
                if (!playerOne && recipient == 6) {
                    recipient = 7;
                }
                binAmount[recipient] += 1;
                giveAwayPile -= 1;
                recipient += 1;
                if (recipient > 13) {
                    recipient = 0;
                }

                System.out.println("Recipient: " + recipient + ", Bin Amounts: " + java.util.Arrays.toString(binAmount) + ", GiveAwayPile: " + giveAwayPile);

                if (giveAwayPile == 0) {
                    lastRecipient = recipient;
                } else {
                    recipient += 1;

                    if (recipient > 13) {
                        recipient = 0;
                    }
                }
            }

            if (playerOne && lastRecipient == 6) {
                playerOne = true;
            } else if (playerOne && binAmount[lastRecipient] == 1 && lastRecipient < 6) {
                binAmount[6] += binAmount[lastRecipient] + binAmount[12 - lastRecipient];
                binAmount[lastRecipient] = 0;
                binAmount[12 - lastRecipient] = 0;
                playerOne = !playerOne;
            } else if (!playerOne && lastRecipient == 13) {
                playerOne = false;
            } else if (!playerOne && binAmount[lastRecipient] == 1 && lastRecipient > 6) {
                binAmount[13] += binAmount[lastRecipient] + binAmount[12 - lastRecipient];
                binAmount[lastRecipient] = 0;
                binAmount[12 - lastRecipient] = 0;
                playerOne = !playerOne;
            } else if (messageCode >= 0) {
                playerOne = !playerOne;
            }

            // checking for end game
            int sideOne = 0;
            int sideTwo = 0;

            for (int j = 0; j < 6; j++) {
                sideOne += binAmount[j];
                sideTwo += binAmount[j + 7];
            }

            if (sideOne == 0 || sideTwo == 0) {
                playing = false;
                System.out.println("Game Over");
                binAmount[6] += sideOne;
                binAmount[13] += sideTwo;

                for (int k = 0; k < 6; k++) {
                    binAmount[k] = 0;
                    binAmount[k + 7] = 0;
                }
            }
        }

        System.out.println();
        System.out.println("The game is over!");

        if (binAmount[13] < binAmount[6]) {
            System.out.println("Player 1 has won the game!");
        } else if (binAmount[13] > binAmount[6]) {
            System.out.println("Player 2 has won the game!");
        } else {
            System.out.println("The game ended in a draw!");
        }

        for (int i = 0; i < binAmount.length; i++) {
            if (binAmount[i] < 10) {
                System.out.print(" " + binAmount[i] + " ");
            } else {
                System.out.print(binAmount[i] + " ");
            }
        }
        System.out.println();

        if (!playerOne) {
            System.out.println("    a   b   c   d   e   f");
        }

        System.out.println("+----+----+----+----+----+----+----+----+");
        System.out.println("|    |" + binAmount[12] + "|" + binAmount[11] 
                + "|" + binAmount[10] + "|" + binAmount[9] 
                + "|" + binAmount[8] + "|" + binAmount[7] + "|    |");
        System.out.println("|" + binAmount[13] + "|----+----+----+----+----+----|" + binAmount[6] + "|");
        System.out.println("|    |" + binAmount[0] + "|" + binAmount[1] 
                + "|" + binAmount[2] + "|" + binAmount[3] 
                + "|" + binAmount[4] + "|" + binAmount[5] + "|    |");
        System.out.println("+----+----+----+----+----+----+----+----+");

        scanner.close();
    }
}