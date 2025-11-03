import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        System.out.println("Welcome to XO ");
        printBoard(board);
        boolean gameOver = false;
        boolean playerTurn = true;

        while (!gameOver) {
            if (playerTurn) {
                System.out.print("Choose position (1–9): ");
                int choice = input.nextInt();

                if (choice < 1 || choice > 9) {
                    System.out.println("Wrong choice try again");
                    continue;
                }

                int row = (choice - 1) / 3;
                int col = (choice - 1) % 3;

                if (board[row][col] != ' ') {
                    System.out.println("Position used try again");
                    continue;
                }

                board[row][col] = 'X';
                playerTurn = false;
            } else {
                int row = random.nextInt(3);
                int col = random.nextInt(3);

                if (board[row][col] == ' ') {
                    board[row][col] = 'O';
                    System.out.println("Computer play at: " + ((row * 3) + col + 1));
                    playerTurn = true;
                } else {
                    continue;
                }
            }

            printBoard(board);
            char winner = checkWinner(board);
            if (winner == 'X') {
                System.out.println("Good you win");
                gameOver = true;
            } else if (winner == 'O') {
                System.out.println("Computer wins");
                gameOver = true;
            } else if (isFull(board)) {
                System.out.println("It is a draw");
                gameOver = true;
            }
        }
    }
    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        int num = 1;
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                char symbol;
                if (board[i][j] == ' ') {
                    symbol = (char) ('0' + num);
                } else {
                    symbol = board[i][j];
                }
                System.out.print(symbol + " | ");
                num++;
            }
            System.out.println();
            System.out.println("-------------");}
    }
    public static char checkWinner(char[][] board) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return board[0][j];
            }
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' ';
    }

    public static boolean isFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
