import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class LoginManager {
//    Display the welcome menu
    public static int showLoginMenu(Scanner input) {
        System.out.println("\n===== BrewMaster POS =====");
        System.out.println("1. Member Login");
        System.out.println("2. Register / Create New Member Account");
        System.out.println("3. Continue as Guest");
        System.out.println("4. Exit");

        System.out.println("Select option(1-4): ");
        int choice = input.nextInt();

        while (choice < 1 || choice > 4) {
            System.out.println("Invalid option. Please select 1-4");
            System.out.println("Select option(1-4): ");
            choice = input.nextInt();
        }

        return choice;
    }
    public static int checkLogin(Scanner input) throws IOException {
        System.out.print("Enter your 4-digit Member ID: ");
        int enteredID = input.nextInt();

//      Open members.txt
        File file = new File("members.txt");
        Scanner fileReader = new Scanner(file);

//        Search for the member ID
        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();
            String[] memberData = line.split(",");

            int storedID = Integer.parseInt(memberData[0].trim());
            String storedName = memberData[1].trim();

            if (storedID == enteredID) {
                System.out.println("Login successful!");
                System.out.println("Welcome back, member " + enteredID + "!");

                fileReader.close();
                return storedID;
            }
        }
//        If member ID is not found
        fileReader.close();
        System.out.println("Invalid member ID. Login failed!");
        return -1;
    }
}
