import java.util.Scanner;
public class MainKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
// Shared 1D Parallel Arrays (Capacity for 50 members)
        int[] memberIDs = new int[50];
        String[] memberNames = new String[50];
        boolean isAdmin = true; // Set to 'true' temporarily to test Option 4!
        memberIDs[0] = 1001;
        memberNames[0] = "Alex";
        memberIDs[1] = 1002;
        memberNames[1] = "Sarah";
        int memberCount = 2;

        String[] items = {"Espresso", "Iced Latte", "Signature Matcha", "Passion Tea"};
        double[] prices = {3.00, 4.50, 5.00, 4.00};
        int[] cart = new int[items.length];
        String customerName = "Sarah";



        String[] menuItems = {"Espresso", "Iced Latte", "Signature Matcha", "Passion Tea"};
        double[] menuPrices = {3.00, 4.50, 5.00, 4.00};
        int[] cartQuantities = new int[menuItems.length];


        boolean isMember = true;


        int authChoice = LoginManager.showLoginMenu(input);

        if (authChoice == 1) {
            int idx = LoginManager.checkLogin(input, memberIDs, memberCount);
            if (idx != -1) {
                customerName = memberNames[idx];
                isMember = true;
            }
        } else if (authChoice == 2) {
             input.nextLine();

            int oldCount = memberCount;

            memberCount = RegistrationManager.register(
                input, memberIDs, memberNames, memberCount
            );    

            if (memberCount > oldCount) {
                customerName = memberNames[memberCount - 1];
                isMember = true;
            } else {
                customerName = "Guest";
                isMember = false;
            }
        } else if (authChoice == 3) {
            customerName = "Guest";
            isMember = false;
         } else if (authChoice == 4) {
            System.out.println("Exiting system. Goodbye!");
            System.exit(0);
        }

        boolean running = true;
        while (running) {
            System.out.println("\n==========================================");
            System.out.println("          BREWMASTER Main Menu            ");
            System.out.println("==========================================");
            System.out.println("Customer: " + customerName + " | Status: " + (isMember ? "Member (15% OFF)" : "Guest"));
            System.out.println("------------------------------------------");
            System.out.println("1. Browse Menu & Add to Cart");
            System.out.println("2. View Cart & Subtotal");
            System.out.println("3. Checkout & Print Receipt");
            System.out.println("4. Exit / Cancel Order");
            System.out.println("------------------------------------------");
            System.out.print("Select Option (1-4): ");

            // Only show admin options to logged-in admins
            if (isAdmin) {
                System.out.println("4. View Transaction History (Admin Only)");
            }
            System.out.println("5. Exit Kiosk");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    CategoryManager.browse(input, menuItems, menuPrices, cartQuantities);
                    break;
                case 2:
                    CartManager.viewCart(menuItems, menuPrices, cartQuantities);
                    break;
                case 3:
                    ReceiptManager.printReceipt(customerName, isMember, menuItems, menuPrices, cartQuantities);
                    break;
                case 4:
                    if (!isAdmin) {
                        System.out.print("\nEnter Admin Passcode to view sales history (Passcode: 1234): ");
                        int pass = input.nextInt();
                        if (pass == 1234) {
                            isAdmin = true; System.out.println("[Admin Login Successful]");
                        } else { System.out.println("[ACCESS DENIED] Invalid Passcode!"); }
                    } if (isAdmin) { ReceiptManager.viewTransactionReport(); }
                    break;
                case 5:
                    System.out.println("\nThank you for using BrewMaster POS! Goodbye!"); running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5."); } }
    }}
