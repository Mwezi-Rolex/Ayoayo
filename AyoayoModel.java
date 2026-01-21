import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class AyoayoModel {
    protected char currentPlayer;
    private int hand;
    private Pit[] a;
    private Pit[] b;
    private Stones potA;
    private Stones potB;
    private ArrayList<ChangeListener> listeners;

    public AyoayoModel(int stoneAmount) {
        hand = 0;
        currentPlayer = 'A';
        a = new Pit[6];
        for (int i = 0; i < 6; i++)
            a[i] = new Pit(stoneAmount);
        b = new Pit[6];
        for (int i = 0; i < 6; i++)
            b[i] = new Pit(stoneAmount);

        potA = new Stones();
        potB = new Stones();

        listeners = new ArrayList<ChangeListener>();
    }

    public void displayBoard() {
        System.out.print("B: ");
        for (int i = 5; i >= 0; i--) {
            System.out.print(b[i].getAmount() + " ");
        }
        System.out.println();
        System.out.println("Pot B: " + potB.getAmount());
        System.out.println("Pot A: " + potA.getAmount());
        System.out.print("A: ");
        for (int i = 0; i < 6; i++) {
            System.out.print(a[i].getAmount() + " ");
        }
        System.out.println();
    }

    public boolean makeMove(int pitNumber) {
        if (currentPlayer == 'A') {
            if (pitNumber < 0 || pitNumber >= 6 || a[pitNumber].getAmount() == 0) {
                return false;
            }
            Turn(currentPlayer, pitNumber);
            currentPlayer = 'B';
        } else {
            if (pitNumber < 0 || pitNumber >= 6 || b[pitNumber].getAmount() == 0) {
                return false;
            }
            Turn(currentPlayer, pitNumber);
            currentPlayer = 'A';
        }
        return true;
    }

    public boolean isGameOver() {
        boolean aEmpty = true;
        boolean bEmpty = true;
        for (int i = 0; i < 6; i++) {
            if (a[i].getAmount() != 0) {
                aEmpty = false;
            }
            if (b[i].getAmount() != 0) {
                bEmpty = false;
            }
        }
        return aEmpty || bEmpty;
    }

    public void declareWinner() {
        int scoreA = potA.getAmount();
        int scoreB = potB.getAmount();
        for (int i = 0; i < 6; i++) {
            scoreA += a[i].getAmount();
            scoreB += b[i].getAmount();
        }
        System.out.println("Final Score - Player A: " + scoreA + ", Player B: " + scoreB);
        if (scoreA > scoreB) {
            System.out.println("Player A wins!");
        } else if (scoreB > scoreA) {
            System.out.println("Player B wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    private void Turn(char Player, int pitNumber) {
        int stones;

        if (Player == 'A') {
            stones = a[pitNumber].takeAll();
            int i = pitNumber + 1;
            boolean flag = false;
            while (stones-- > 0) {
                if (i == 6 && !flag) {
                    potA.addStones(1);
                    i = 0;
                    flag = true;
                } else if (flag) {
                    if (i == 6) {
                        i = 0;
                        flag = false;
                        if (stones == 0 && a[i].getAmount() == 0) {
                            potA.addStones(b[5 - i].takeAll() + 1);
                        } else {
                            a[i].addStone();
                            i++;
                        }
                    } else {
                        b[i].addStone();
                        i++;
                    }
                } else {
                    if (stones == 0 && a[i].getAmount() == 0) {
                        potA.addStones(b[5 - i].takeAll() + 1);
                    } else {
                        a[i].addStone();
                        i++;
                    }
                }
            }
        } else {
            stones = b[pitNumber].takeAll();
            int i = pitNumber + 1;
            boolean flag = false;
            while (stones-- > 0) {
                if (i == 6 && !flag) {
                    potB.addStones(1);
                    i = 0;
                    flag = true;
                } else if (flag) {
                    if (i == 6) {
                        i = 0;
                        flag = false;
                        if (stones == 0 && b[i].getAmount() == 0) {
                            potB.addStones(a[5 - i].takeAll() + 1);
                        } else {
                            b[i].addStone();
                            i++;
                        }
                    } else {
                        a[i].addStone();
                        i++;
                    }
                } else {
                    if (stones == 0 && b[i].getAmount() == 0) {
                        potB.addStones(a[5 - i].takeAll() + 1);
                    } else {
                        b[i].addStone();
                        i++;
                    }
                }
            }
        }
    }
}