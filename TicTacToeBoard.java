
import java.util.Random;

public class TicTacToeBoard{

    // Function to check if move is valid
    public static boolean isValidMove(char[] board, int slot) {
        if (board[slot] == ' ') {
            return true;
        }
        return false;
    }

    // Function for computer to make a random move
    public static void computerMove(char[] board) {
        Random rand = new Random();
        int slot;

        // Loop until a valid slot is found
        while (true) {

            // Generate random number from 0 to 8
            slot = rand.nextInt(9);

            // Check validity using reused logic
            if (isValidMove(board, slot)) {
                board[slot] = 'O'; // Computer symbol
                System.out.println("Computer placed O in slot: " + (slot + 1));
                break;
            }
        }
    }

    // Main method to test the function
    public static void main(String[] args) {

        // Create board with 9 empty spaces
        char[] board = {
            ' ', ' ', ' ',
            ' ', ' ', ' ',
            ' ', ' ', ' '
        };

        // Example: mark some slots as already taken
        board[0] = 'X';
        board[4] = 'X';

        // Call computer move
        computerMove(board);

        // Display board
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < board.length; i++) {
            System.out.print(board[i] + " ");
            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
    }
}
