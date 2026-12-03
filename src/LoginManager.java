import java.util.Scanner;

public class LoginManager {
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }
    public static int showLoginMenu(Scanner input) {
        System.out.println("\n========== BREWMASTER POS ==========");
        System.out.println("1. Member Login");
        System.out.println("2. Register New Member");
        System.out.println("3. Continue as Guest");
        System.out.println("4. Exit");
        int choice = readInt(input, "Select an option (1-4): ");
        while (choice < 1 || choice > 4) {
            System.out.println("Invalid option.");
            choice = readInt(input, "Select an option (1-4): ");
        }
        return choice;
    }
    public static int checkLogin(Scanner input, int[] memberIDs,
                                 String[] memberNames, int memberCount) {
        int enteredID = readInt(input, "Enter your Member ID: ");
        for (int i = 0; i < memberCount; i++) {
            if (memberIDs[i] == enteredID) {
                System.out.println("Login successful. Welcome, " + memberNames[i] + "!");
                return i;
            }
        }
        System.out.println("Member ID not found.");
        return -1;
    }
    public static boolean checkAdmin(Scanner input) {
        int passcode = readInt(input, "Enter admin passcode: ");
        if (passcode == 1234) {
            System.out.println("Admin login successful.");
            return true;
        }
        System.out.println("Access denied. Incorrect passcode.");
        return false;
    }
}
