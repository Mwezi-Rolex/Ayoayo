public class AyoAyoOriginal {
    public static void main(String[] args) {
        int[] binAmount = {4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 0};
        boolean playing = true;
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        while (playing) {
            for (int i = 0; i < binAmount.length; i++) {
                if (binAmount[i] < 10) {
                    System.out.print("0" + binAmount[i] + " ");
                } else {
                    System.out.print(binAmount[i] + " ");
                }
            }
            System.out.println();

            System.out.println("+----+----+----+----+----+----+----+----+");
            System.out.println("|    |    |    |    |    |    |    |    |");
            System.out.println("|    |----+----+----+----+----+----|    |");
            System.out.println("|    |    |    |    |    |    |    |    |");
            System.out.println("+----+----+----+----+----+----+----+----+");

            System.out.print("Enter 'q' to QUIT the game: ");
            String userInput = scanner.nextLine();

            if (userInput.equals("q")) {
                playing = false;
            }
        }

        scanner.close();
    }
}