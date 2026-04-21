import java.util.Scanner;

public class UC3 {

    // Method to get slot number from user
    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        System.out.print("Enter a slot number (1-9): ");
        slot = sc.nextInt();   // Read integer input

        return slot;           // Return the value to game logic
    }

    public static void main(String[] args) {
        int userChoice = getUserSlot();   // Calling the method

        System.out.println("You selected slot: " + userChoice);
    }
}