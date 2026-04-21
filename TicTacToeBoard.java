public class TicTacToeBoard{

    // Method to update the board
    public static void updateBoard(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol; // Place symbol at the given position
    }

    // Example usage
    public static void main(String[] args) {

        // Initialize board
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int row = 0;
        int col = 2;
        char symbol = 'X';

        // Update board
        updateBoard(board, row, col, symbol);

        // Display updated board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}