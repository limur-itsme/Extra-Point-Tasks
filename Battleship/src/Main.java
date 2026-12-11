import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        char[][] playersBoard = new char[10][10];
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        for (int i = 0; i < playersBoard.length; i++) {
            for (int j = 0; j < playersBoard[i].length; j++) {
                playersBoard[i][j] = '~';
            }
        }
        boardPrint(playersBoard, false);
        System.out.println();

        int placedPlayerShips = 0;
        while (placedPlayerShips < 3) {
            System.out.println("Place ship #" + (placedPlayerShips + 1) + " of 3.");
            System.out.println("Row(0-9): ");
            int row = scanner.nextInt();
            if (row > 9 || row < 0) {
                System.out.println("Invalid input! Please enter 0-9.");
                continue;
            }
            System.out.println("Column(0-9): ");
            int column = scanner.nextInt();
            if (column > 9 || column < 0) {
                System.out.println("Invalid input! Please enter 0-9.");
                continue;
            }
            if (playersBoard[row][column] == '~') {
                playersBoard[row][column] = 'S';
                placedPlayerShips++;
            } else {
                System.out.println("There you already have ship!");
                continue;
            }
        }

        char[][] computerBoard = new char[10][10];
        for (int i = 0; i < computerBoard.length; i++) {
            for (int j = 0; j < computerBoard[i].length; j++) {
                computerBoard[i][j] = '~';
            }
        }

        int placedComputerShips = 0;
        while (placedComputerShips < 3) {
            int row = random.nextInt(computerBoard.length);
            int column = random.nextInt(computerBoard.length);
            if (computerBoard[row][column] == '~') {
                computerBoard[row][column] = 'S';
                placedComputerShips++;
            } else {
                continue;
            }
        }

        int playerShipsLeft = 3;
        int computerShipsLeft = 3;
        int playerShots = 0;
        int computerShots = 0;

        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            System.out.println("\nYour board:");
            boardPrint(playersBoard, false);
            System.out.println("\nEnemy board:");
            boardPrint(computerBoard, true);
            System.out.println();

            System.out.println("Attack Row(0-9): ");
            int row = scanner.nextInt();
            if (row > 9 || row < 0) {
                System.out.println("Invalid input! Please enter 0-9.");
                continue;
            }
            System.out.println("Attack Column(0-9): ");
            int column = scanner.nextInt();
            if (column > 9 || column < 0) {
                System.out.println("Invalid input! Please enter 0-9.");
                continue;
            }

            if (computerBoard[row][column] == 'X' || computerBoard[row][column] == 'o') {
                System.out.println("You already shot here! Try again.");
                continue;
            }

            playerShots++;
            if (computerBoard[row][column] == 'S') {
                computerBoard[row][column] = 'X';
                computerShipsLeft--;
                System.out.println("Hit!");
            } else {
                computerBoard[row][column] = 'o';
                System.out.println("Miss.");
            }

            if (computerShipsLeft == 0) {
                break;
            }

            int compRow;
            int compCol;
            while (true) {
                compRow = random.nextInt(playersBoard.length);
                compCol = random.nextInt(playersBoard.length);
                if (playersBoard[compRow][compCol] != 'X' && playersBoard[compRow][compCol] != 'o') {
                    break;
                }
            }

            computerShots++;
            if (playersBoard[compRow][compCol] == 'S') {
                playersBoard[compRow][compCol] = 'X';
                playerShipsLeft--;
                System.out.println("Computer shot (" + compRow + ", " + compCol + ") -> Hit!");
            } else {
                playersBoard[compRow][compCol] = 'o';
                System.out.println("Computer shot (" + compRow + ", " + compCol + ") -> Miss.");
            }
        }

        System.out.println("\nFinal boards:");
        System.out.println("Your board:");
        boardPrint(playersBoard, false);
        System.out.println("\nEnemy board:");
        boardPrint(computerBoard, false);
        System.out.println();

        if (computerShipsLeft == 0) {
            System.out.println("You win! Valid shots made: " + playerShots);
        } else {
            System.out.println("Computer wins! Computer valid shots: " + computerShots + " | Your valid shots: " + playerShots);
        }
    }

    public static void boardPrint(char[][] anyBoard, boolean hideShips) {
        for (int i = 0; i < anyBoard.length; i++) {
            System.out.println();
            for (int j = 0; j < anyBoard[i].length; j++) {
                if (hideShips && anyBoard[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(anyBoard[i][j] + " ");
                }
            }
        }
    }
}