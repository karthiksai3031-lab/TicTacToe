import java.util.Random;
import java.util.Scanner;

public class TicTacToeBoard {

    static char[] board = {
        ' ', ' ', ' ',
        ' ', ' ', ' ',
        ' ', ' ', ' '
    };

    static boolean gameWon = false;
    static boolean draw = false;
    static char currentPlayer = 'X'; // Player starts

    public static void main(String[] args) {

        // Main game loop
        while (!gameWon && !draw) {

            displayBoard();

            if (currentPlayer == 'X') {
                playerMove();
            } else {
                computerMove();
            }

            // Check game state
            gameWon = checkWin(currentPlayer);
            draw = checkDraw();

            // Switch turn if game not finished
            if (!gameWon && !draw) {
                switchTurn();
            }
        }

        displayBoard();

        if (gameWon) {
            System.out.println("Player " + currentPlayer + " wins!");
        } else {
            System.out.println("Game is a draw.");
        }
    }

    // Player move
    public static void playerMove() {
        Scanner scanner = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter slot (1-9): ");
            slot = scanner.nextInt() - 1;

            if (isValidMove(slot)) {
                board[slot] = 'X';
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }

    // Computer random move
    public static void computerMove() {
        Random rand = new Random();
        int slot;

        while (true) {
            slot = rand.nextInt(9);

            if (isValidMove(slot)) {
                board[slot] = 'O';
                System.out.println("Computer chose slot: " + (slot + 1));
                break;
            }
        }
    }

    // Check valid move
    public static boolean isValidMove(int slot) {
        return board[slot] == ' ';
    }

    // Switch turn
    public static void switchTurn() {
        if (currentPlayer == 'X') {
            currentPlayer = 'O';
        } else {
            currentPlayer = 'X';
        }
    }

    // Check win condition
    public static boolean checkWin(char player) {

        int[][] winPositions = {
            {0,1,2}, {3,4,5}, {6,7,8}, // rows
            {0,3,6}, {1,4,7}, {2,5,8}, // columns
            {0,4,8}, {2,4,6}           // diagonals
        };

        for (int[] pos : winPositions) {
            if (board[pos[0]] == player &&
                board[pos[1]] == player &&
                board[pos[2]] == player) {
                return true;
            }
        }

        return false;
    }

    // Check draw condition
    public static boolean checkDraw() {
        for (char c : board) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }

    // Display board
    public static void displayBoard() {
        System.out.println();
        for (int i = 0; i < board.length; i++) {
            System.out.print(board[i] + " ");
            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}
