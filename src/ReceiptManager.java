import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Scanner;

public class ReceiptManager {
    public static void printReceipt(String name, boolean isMember, String[] items, double[] prices, int[] cart) {
        double rawSubtotal = 0.0;
        boolean hasItems = false;
        System.out.println("\n==================================================");
        System.out.println("            BREWMASTER CAFÉ RECEIPT            ");
        System.out.println("==================================================");
        System.out.println("Customer Name: " + name);
        System.out.println("Status       : " + (isMember ? "Registered Member (15% OFF)" : "Guest"));
        System.out.println("--------------------------------------------------");
        System.out.println("ITEMS ORDERED:");

        // Loop through cart array to display ordered items
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                hasItems = true;
                double itemTotal = cart[i] * prices[i];
                rawSubtotal += itemTotal;

                System.out.printf("%-20s x %d = $%.2f%n", items[i], cart[i], itemTotal);
            }
        }
        if (!hasItems) {
            System.out.println("   [No items in cart]   ");
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Subtotal                  : $%.2f\n", rawSubtotal);

        // 15% Member Discount Calculation
        double discount = 0.0;
        if (isMember) {
            discount = rawSubtotal * 0.15;
            System.out.printf("Member Discount (15%% OFF) : -$%.2f\n", discount);
        }

        double discountedSubtotal = rawSubtotal - discount;

        // 8% Sales Tax Calculation
        double tax = discountedSubtotal * 0.08;
        double grandTotal = discountedSubtotal + tax;

        if (isMember) {
            System.out.printf("Subtotal after Discount   : $%.2f\n", discountedSubtotal);
        }
        System.out.printf("Sales Tax (8%%)            : $%.2f\n", tax);
        System.out.println("==================================================");
        System.out.printf("Grand Total               : $%.2f\n", grandTotal);
        System.out.println("==================================================");
        System.out.println("Thank you, " + name + "! Enjoy your drinks!");
        System.out.println("==================================================");

        // File I/O Implementation
        saveOrderToFile(name, isMember, items, prices, cart, rawSubtotal, discount, tax, grandTotal);
    }

    // Append the transaction details to order.txt
    private static void saveOrderToFile(String name, boolean isMember, String[] items, double[] prices, int[] cart,
                                        double subtotal, double discount, double tax, double grandTotal) {
        try (PrintWriter writer = (new PrintWriter(new FileWriter("orders.csv", true)))) {
            writer.println("======================================================");
            writer.println("TRANSACTION RECORD - " + new Date());
            writer.println("Customer: " + name + "|Status: " + (isMember ? "Member" : "Guest"));
            writer.println("======================================================");

            for (int i = 0; i < cart.length; i++) {
                if (cart[i] > 0) {
                    writer.printf("%-20s x %d = $%.2f%n", items[i], cart[i], (cart[i] * prices[i]));
                }
            }
            writer.println("======================================================");
            writer.printf("Subtotal: $%.2f%n", subtotal);
            if (isMember) {
                writer.printf("Member Discount (15%% OFF): -$%.2f%n", discount);
            }
            writer.printf("Sales Tax (8%%): $%.2f%n", tax);
            writer.printf("Grand Total: $%.2f%n", grandTotal);
            writer.println("======================================================");

            System.out.println("System Notification: Order saved successfully to orders.csv");

        } catch (IOException e) {
            System.out.println("Could not save order to file." + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred while saving the order." + e.getMessage());
        }
    }

    // File input: Read Back Transaction report
    public static void viewTransactionReport() {
        File orderFile = new File("orders.csv");

        System.out.println("\n==================================================");
        System.out.println(" BREWMASTER TRANSACTION HISTORY ");
        System.out.println("==================================================");

        if (!orderFile.exists()) {
            System.out.println("No transaction history found.");
            return;
        }
        try (Scanner fileScanner = new Scanner(orderFile)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(line);
            }
            System.out.println("End of Transaction History");
        } catch (IOException e) {
            System.out.println("Error reading transaction history." + e.getMessage());
        }
    }

}
