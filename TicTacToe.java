import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        // Initialize 3x3 board
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        char player = 'X';
        boolean gameover = false;
        int moves = 0; // count moves for draw detection
        Scanner sc = new Scanner(System.in);

        while (!gameover) {
            printBoard(board);
            System.out.println("Player " + player + ", enter row and column (0-2):");

            int i = sc.nextInt();
            int j = sc.nextInt();

            if (i >= 0 && i < 3 && j >= 0 && j < 3 && board[i][j] == ' ') {
                board[i][j] = player;
                moves++;

                gameover = haveWon(board, player);
                if (gameover) {
                    printBoard(board);
                    System.out.println("Player " + player + " has won!");
                } else if (moves == 9) {
                    printBoard(board);
                    System.out.println("It's a draw!");
                    break;
                } else {
                    player = (player == 'X') ? 'O' : 'X'; // switch players
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }

        sc.close();
    }

    public static boolean haveWon(char[][] board, char player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}
