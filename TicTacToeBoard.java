public class TicTacToeBoard{

    // Utility method to convert slot number to row and column
    public static int[] convertSlotToPosition(int slot) {
        int row = (slot - 1) / 3; // Division
        int col = (slot - 1) % 3; // Modulo

        return new int[] { row, col };
    }

    // Example usage
    public static void main(String[] args) {
        int slot = 5;

        int[] position = convertSlotToPosition(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}