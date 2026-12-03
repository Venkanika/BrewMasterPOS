
import java.util.Scanner;
import java.util.ArrayList;

public class MainKiosk {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Shared 1D Parallel Arrays (Capacity for 50 members)
        int[] memberIDs = new int[50];
        String[] memberNames = new String[50];

        memberIDs[0] = 1001;
        memberNames[0] = "Alex";

        memberIDs[1] = 1002;
        memberNames[1] = "Sarah";

        int memberCount = 2;


        // Load regular drinks from menu.txt
        ArrayList<String> itemList = new ArrayList<>();
        ArrayList<Double> priceList = new ArrayList<>();

        CategoryManager.loadMenu(itemList, priceList);

        // Convert ArrayLists into arrays
        String[] menuItems = itemList.toArray(new String[0]);

        double[] menuPrices = new double[priceList.size()];

        for (int i = 0; i < priceList.size(); i++) {
            menuPrices[i] = priceList.get(i);
        }

        // Create an empty cart
        int[] cartQuantities = new int[menuItems.length];


        String currentName = "Guest";
        boolean isMember = false;

        // Login / Registration / Guest
        int authChoice = LoginManager.showLoginMenu(input);

        if (authChoice == 1) {

            int idx = LoginManager.checkLogin(
                    input, memberIDs, memberCount
            );

            if (idx != -1) {
                currentName = memberNames[idx];
                isMember = true;
            }

        } else if (authChoice == 2) {

            // Clear the Enter key left by nextInt()
            input.nextLine();

            int previousCount = memberCount;

            memberCount = RegistrationManager.register(
                    input, memberIDs, memberNames, memberCount
            );

            // Check if registration was successful
            if (memberCount > previousCount) {
                currentName = memberNames[memberCount - 1];
                isMember = true;
            }

        } else if (authChoice == 3) {

            currentName = "Guest";
            isMember = false;

        } else if (authChoice == 4) {

            System.out.println("Thank you for visiting BrewMaster!");
            input.close();
            return;
        }


        // Main Menu
        boolean running = true;

        while (running) {

            System.out.println("\n==========================================");
            System.out.println("          BREWMASTER Main Menu            ");
            System.out.println("==========================================");

            System.out.println(
                    "Customer: " + currentName +
                            " | Status: " + (isMember ? "Member (15% OFF)" : "Guest")
            );

            System.out.println("------------------------------------------");
            System.out.println("1. Browse Menu & Add to Cart");
            System.out.println("2. View Cart & Subtotal");
            System.out.println("3. Checkout & Print Receipt");
            System.out.println("4. Exit / Cancel Order");
            System.out.println("------------------------------------------");

            System.out.print("Select Option (1-4): ");

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    CategoryManager.browse(
                            input, menuItems, menuPrices, cartQuantities
                    );
                    break;

                case 2:
                    CartManager.viewCart(
                            menuItems, menuPrices, cartQuantities
                    );
                    break;

                case 3:
                    ReceiptManager.printReceipt(
                            currentName,
                            isMember,
                            menuItems,
                            menuPrices,
                            cartQuantities
                    );

                    running = false;
                    break;

                case 4:
                    System.out.println("\nSession ended. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please select between 1 and 4."
                    );
            }
        }

        input.close();
    }
}
