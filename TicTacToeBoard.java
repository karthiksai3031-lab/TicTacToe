import java.util.Scanner;
public class TicTacToeBoard{

    // Method to get slot number from user
    public static int getPlayerSlot() {
        Scanner scanner = new Scanner(System.in);
        int slot;

        System.out.print("Enter a slot number (1-9): ");
        slot = scanner.nextInt();

        // Validate input range
        while (slot < 1 || slot > 9) {
            System.out.print("Invalid slot. Please enter a number between 1 and 9: ");
            slot = scanner.nextInt();
        }

        return slot; // Return valid slot value
    }

    // Example main method showing usage
    public static void main(String[] args) {
        int selectedSlot;

        selectedSlot = getPlayerSlot(); // Control returns to game logic

        System.out.println("You selected slot: " + selectedSlot);
    }
}