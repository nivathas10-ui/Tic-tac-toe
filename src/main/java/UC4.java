import java.util.Scanner;

/**
 * TicTacToe
 * UC4 converts a user-entered slot number (1–9) into corresponding
 * row and column indices of a 2D array.
 */
public class UC4 {

    /**
     * Entry point of the program.
     * Reads slot input and prints corresponding row & column.
     */
    public static void main(String[] args) {

        int slot = getUserSlot();   // Take input from user

        System.out.println("Row: " + getRowFromSlot(slot));
        System.out.println("Column: " + getColFromSlot(slot));
    }

    /**
     * Reads slot number from user
     * Input: 1–9
     * Output: slot value
     */
    static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    /**
     * Converts slot number into row index (0–2)
     */
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    /**
     * Converts slot number into column index (0–2)
     */
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }
}