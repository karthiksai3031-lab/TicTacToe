public class TicTacToeBoard{

    // Method to validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Boundary checking (row and column must be 0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            return false;
        }

        // Move is valid
        return true;
    }

    // Example usage
    public static void main(String[] args) {

        // Create empty board
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int row = 1;
        int col = 1;

        if (isValidMove(board, row, col)) {
            System.out.println("Move accepted");
        } else {
            System.out.println("Move rejected");
        }
    }
}