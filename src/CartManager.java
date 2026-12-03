
public class CartManager {

    public static void viewCart(String[] items,
                                double[] prices,
                                int[] cart) {

        double subtotal = 0;
        boolean empty = true;

        System.out.println("\n========== YOUR SHOPPING CART ==========");

        for (int i = 0; i < items.length; i++) {

            if (cart[i] > 0) {

                empty = false;

                double itemTotal = prices[i] * cart[i];

                System.out.printf(
                        "%s x %d = $%.2f%n",
                        items[i],
                        cart[i],
                        itemTotal
                );

                subtotal += itemTotal;
            }
        }

        if (empty) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("----------------------------------------");
            System.out.printf("Subtotal: $%.2f%n", subtotal);
        }

        System.out.println("========================================");
    }
}
