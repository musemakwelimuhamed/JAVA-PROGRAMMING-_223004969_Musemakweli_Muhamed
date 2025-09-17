import java.util.Scanner;

public class SupermarketBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Ask how many items
        System.out.print("Enter number of different items: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        // Arrays to store item details
        String[] itemNames = new String[n];
        double[] prices = new double[n];
        int[] quantities = new int[n];
        double[] subtotals = new double[n];

        double total = 0;

        // Step 2 & 3: Input using for loop
        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1) + ":");
            System.out.print("Enter item name: ");
            itemNames[i] = sc.nextLine();

            System.out.print("Enter price per unit: ");
            prices[i] = sc.nextDouble();

            System.out.print("Enter quantity: ");
            quantities[i] = sc.nextInt();
            sc.nextLine(); 

            // Step 4: Calculate subtotal
            subtotals[i] = prices[i] * quantities[i];
            total += subtotals[i];
        }

        // Step 5: Apply discount
        double discount = 0;
        if (total > 50000) {
            discount = total * 0.05;
        }
        double finalAmount = total - discount;

        // Step 6: Print receipt
        System.out.println("\n========== RECEIPT ==========");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Qty", "Price", "Subtotal");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s %-10d %-10.2f %-10.2f\n",
                    itemNames[i], quantities[i], prices[i], subtotals[i]);
        }

        System.out.println("-------------------------------");
        System.out.printf("Grand Total: %.2f\n", total);
        System.out.printf("Discount: %.2f\n", discount);
        System.out.printf("Final Amount Payable: %.2f\n", finalAmount);
        System.out.println("===============================");
        
        sc.close();
    }
}
