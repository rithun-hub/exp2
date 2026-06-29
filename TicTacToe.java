import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initBoard();

        boolean gameOver = false;
        int movesPlayed = 0;

        System.out.println("===== TIC TAC TOE =====");
        printBoard();

        while (!gameOver) {
            System.out.println("\nPlayer " + currentPlayer + "'s turn.");
            System.out.print("Enter row (1-3): ");
            int row = sc.nextInt() - 1;
            System.out.print("Enter column (1-3): ");
            int col = sc.nextInt() - 1;

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid input! Enter values between 1 and 3.");
                continue;
            }

            if (board[row][col] != '-') {
                System.out.println("Cell already taken! Try again.");
                continue;
            }

            board[row][col] = currentPlayer;
            movesPlayed++;
            printBoard();

            if (checkWin()) {
                System.out.println("\n Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (movesPlayed == 9) {
                System.out.println("\nIt's a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static boolean checkWin() {
        // Rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '-' && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return true;
            if (board[0][i] != '-' && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return true;
        }
        // Diagonals
        if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return true;
        if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return true;

        return false;
    }
}
