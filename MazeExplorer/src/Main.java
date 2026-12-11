import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] labirint = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 2, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        int xPlayer = 1;
        int yPlayer = 3;
        int moves = 0;
        for (int i = 0; i < labirint.length; i++) {
            System.out.println();
            for (int j = 0; j < labirint[i].length; j++) {
                if (i == yPlayer && j == xPlayer) {
                    System.out.print("P");
                } else if (labirint[i][j] == 1) {
                    System.out.print("#");
                } else if (labirint[i][j] == 0) {
                    System.out.print(".");
                } else if (labirint[i][j] == 2) {
                    System.out.print("E");
                }
            }
        }
        System.out.println("\nMoves: " + moves);
        while (!(xPlayer == 3 && yPlayer == 1)) {
            System.out.println("Move: ");
            String move = scanner.nextLine().trim().toLowerCase();
            if (move.equalsIgnoreCase("exit")) {
                break;
            }
            if (move.equalsIgnoreCase("right")) {
                if (labirint[yPlayer][xPlayer + 1] != 1) {
                    xPlayer++;
                    moves++;
                    System.out.println("Player moves one cell right\nMoves: " + moves);
                } else {
                    System.out.println("Something is wrong!\nMoves: " + moves);
                }
            } else if (move.equalsIgnoreCase("up")) {
                if (labirint[yPlayer - 1][xPlayer] != 1) {
                    yPlayer--;
                    moves++;
                    System.out.println("Player moves one cell up\nMoves: " + moves);
                } else {
                    System.out.println("Something is wrong!\nMoves: " + moves);
                }
            } else if (move.equalsIgnoreCase("left")) {
                if (labirint[yPlayer][xPlayer - 1] != 1) {
                    xPlayer--;
                    moves++;
                    System.out.println("Player moves one cell left\nMoves: " + moves);
                } else {
                    System.out.println("Something is wrong!\nMoves: " + moves);
                }
            } else if (move.equalsIgnoreCase("down")) {
                if (labirint[yPlayer + 1][xPlayer] != 1) {
                    yPlayer++;
                    moves++;
                    System.out.println("Player moves one cell down\nMoves: " + moves);
                } else {
                    System.out.println("Something is wrong!\nMoves: " + moves);
                }
            } else {
                System.out.println("Invalid input! Please try again!");
                continue;
            }
            for (int i = 0; i < labirint.length; i++) {
                System.out.println();
                for (int j = 0; j < labirint[i].length; j++) {
                    if (i == yPlayer && j == xPlayer) {
                        System.out.print("P");
                    } else if (labirint[i][j] == 1) {
                        System.out.print("#");
                    } else if (labirint[i][j] == 0) {
                        System.out.print(".");
                    } else if (labirint[i][j] == 2) {
                        System.out.print("E");
                    }
                }
            }
            System.out.println();
        }
        if (xPlayer == 3 && yPlayer == 1) {
            System.out.println("Congratulations! You win in " + moves + " moves!");
        } else {
            System.out.println("You exited after " + moves + " moves!");
        }
    }
}