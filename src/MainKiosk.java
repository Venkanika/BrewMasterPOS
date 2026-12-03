import java.util.Scanner;
import java.io.IOException;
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


        String[] menuItems = {"Espresso", "Iced Latte", "Signature Matcha", "Passion Tea"};
        double[] menuPrices = {3.00, 4.50, 5.00, 4.00};
        int[] cartQuantities = new int[menuItems.length];

        String currentName = "Guest";
        boolean isMember = false;


        int authChoice = LoginManager.showLoginMenu(input);

        if (authChoice == 1) {
            try {
                int memberID = LoginManager.checkLogin(input);

                if (memberID != -1) {
                    isMember = true;
                }

            } catch (IOException e) {
                System.out.println("Error reading members.txt: " + e.getMessage());
            }
        } else if (authChoice == 2) {
            currentName = RegistrationManager.register(input, memberIDs, memberNames, memberCount);
            isMember = true;
            memberCount++;
        } else if (authChoice == 3) {
            currentName = "Guest";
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
            System.out.println("Customer: " + currentName + " | Status: " + (isMember ? "Member (15% OFF)" : "Guest"));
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
                    CategoryManager.browse(input, menuItems, menuPrices, cartQuantities);
                    break;
                case 2:
                    CartManager.viewCart(menuItems, menuPrices, cartQuantities);
                    break;
                case 3:
                    ReceiptManager.printReceipt(currentName, isMember, menuItems, menuPrices, cartQuantities);
                    running = false;
                    break;
                case 4:
                    System.out.println("\nSession ended. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }
        }
    }}