import java.util.ArrayList;
import java.util.Scanner;
public class MainKiosk {
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Load drinks from menu.csv
        ArrayList<String> itemList = new ArrayList<>();
        ArrayList<Double> priceList = new ArrayList<>();
        CategoryManager.loadMenu(itemList, priceList);
        if (itemList.isEmpty()) {
            System.out.println("No menu items were loaded. Please check menu.csv.");
            input.close();
            return;
        }
        // Convert ArrayLists into arrays for the POS application
        String[] menuItems = itemList.toArray(new String[0]);
        double[] menuPrices = new double[priceList.size()];
        for (int i = 0; i < priceList.size(); i++) {
            menuPrices[i] = priceList.get(i);
        }
        int[] cart = new int[menuItems.length];
        // Load saved members from members.csv
        int[] memberIDs = new int[100];
        String[] memberNames = new String[100];
        int memberCount = RegistrationManager.loadMembers(memberIDs, memberNames);
        String customerName = "Guest";
        boolean isMember = false;
        int authChoice = LoginManager.showLoginMenu(input);
        switch (authChoice) {
            case 1: {
                int memberIndex = LoginManager.checkLogin(input, memberIDs, memberNames, memberCount);
                if (memberIndex >= 0) {
                    customerName = memberNames[memberIndex];
                    isMember = true;
                } else {
                    System.out.println("Login was not successful. Continuing as Guest.");
                }
                break;
            }
            case 2: {
                int updatedCount = RegistrationManager.register(input, memberIDs, memberNames, memberCount);
                if (updatedCount > memberCount) {
                    memberCount = updatedCount;
                    customerName = memberNames[memberCount - 1];
                    isMember = true;
                } else {
                    System.out.println("Registration was not completed. Continuing as Guest.");
                }
                break;
            }
            case 3:
                customerName = "Guest";
                isMember = false;
                break;
            case 4:
                System.out.println("Goodbye!");
                input.close();
                return;
            default:
                // showLoginMenu validates the choice
                break;
        }
        boolean running = true;
        while (running) {
            System.out.println("\n==========================================");
            System.out.println("             BREWMASTER POS");
            System.out.println("==========================================");
            System.out.println("Customer: " + customerName + " | Status: "
                    + (isMember ? "Member (15% OFF)" : "Guest"));
            System.out.println("1. Browse Menu & Add to Cart");
            System.out.println("2. View Cart & Subtotal");
            System.out.println("3. Checkout & Print Receipt");
            System.out.println("4. View Transaction History (Admin Only)");
            System.out.println("5. Exit Kiosk");
            int choice = readInt(input, "Select an option (1-5): ");
            switch (choice) {
                case 1:
                    CategoryManager.browse(input, menuItems, menuPrices, cart);
                    break;
                case 2:
                    CartManager.viewCart(menuItems, menuPrices, cart);
                    break;
                case 3:
                    ReceiptManager.printReceipt(customerName, isMember, menuItems, menuPrices, cart);
                    break;
                case 4:
                    if (LoginManager.checkAdmin(input)) {
                        ReceiptManager.viewTransactionReport();
                    }
                    break;
                case 5:
                    System.out.println("Thank you for using BrewMaster POS. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
        input.close();
    }
}
