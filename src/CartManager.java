import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class CategoryManager {

    // Load regular drinks from menu.txt
    public static void loadMenu(ArrayList<String> items,
                                ArrayList<Double> prices) {

        try {
            Scanner file = new Scanner(new File("menu.txt"));

            while (file.hasNextLine()) {
                String line = file.nextLine().trim();

                // Skip empty lines and comments
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] data = line.split(",");

                // Check if the line has all required information
                if (data.length < 4) {
                    continue;
                }

                String name = data[0].trim();
                double price;
                String type = data[3].trim();

                try {
                    price = Double.parseDouble(data[1].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                // Only add regular drinks to the menu
                if (type.equalsIgnoreCase("Regular")) {
                    items.add(name);
                    prices.add(price);
                }
            }

            file.close();

            System.out.println("Menu loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error reading menu.txt: " + e.getMessage());
        }
    }


    // Display drinks and allow customers to add items to cart
    public static void browse(Scanner input, String[] items,
                              double[] prices, int[] cart) {

        boolean addAnother = true;

        while (addAnother) {

            System.out.println("\n DRINK MENU ");

            for (int i = 0; i < items.length; i++) {
                System.out.printf(
                        "%d. %s - $%.2f%n",
                        i + 1,
                        items[i],
                        prices[i]
                );
            }

            System.out.print("Select drink (1-" + items.length + "): ");
            int item = input.nextInt();

            if (item < 1 || item > items.length) {
                System.out.println("Invalid drink number!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }

            if (cart == null
                    || cart.length < items.length
                    || prices.length < items.length) {

                System.out.println(
                        "Error: Menu, prices, and cart do not match."
                );
                return;
            }

            int cartIndex = item - 1;
            cart[cartIndex] += quantity;

            System.out.println(
                    "Added to cart: "
                            + quantity + " x " + items[cartIndex]
            );

            System.out.print("Add another item? (1 = Yes, 0 = No): ");
            int choice = input.nextInt();

            if (choice == 1) {
                addAnother = true;
            } else if (choice == 0) {
                addAnother = false;
            } else {
                System.out.println(
                        "Invalid choice. Returning to main menu."
                );
                addAnother = false;
            }
        }
    }
}
