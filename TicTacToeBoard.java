import java.util.Random;
public class TicTacToeBoard{

    // Method to detect if a player has won
    public static boolean checkWin(char[] board, char player) {

        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board[i] == player &&
                board[i + 1] == player &&
                board[i + 2] == player) {
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[i] == player &&
                board[i + 3] == player &&
                board[i + 6] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0] == player &&
            board[4] == player &&
            board[8] == player) {
            return true;
        }

        if (board[2] == player &&
            board[4] == player &&
            board[6] == player) {
            return true;
        }

        return false; // No win found
    }

    // Main method to test
    public static void main(String[] args) {

        char[] board = {
            'X', 'X', 'X',
            'O', ' ', 'O',
            ' ', ' ', ' '
        };

        char currentPlayer = 'X';

        if (checkWin(board, currentPlayer)) {
            System.out.println("Player " + currentPlayer + " has won the game!");
        } else {
            System.out.println("No winner yet.");
        }
    }
}