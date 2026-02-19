import java.util.Scanner;
public class DiscountCalculator {
    public static void main(String[] args) {
        //Create a Scanner object to read user input
        Scanner scanner = new Scanner (System.in);
        
        // Ask user to enter purchase amount
        System.out.print("Enter purchase amount: ");
        double amount = scanner.nextDouble();

        // Variable to store discount 
        double discount = 0.0;

        // Determine discount based on purchase amount 
        if (amount > 1000) {
            discount = 0.10; // Discount 10%
        } else if (amount >= 500) {
            discount = 0.05; // Discount 5%
        } else {
            discount = 0.0; // No discount 
    }

    // Calculate total price after discount 
    double discountAmount = amount * discount;
    double totalPrice =amount - discountAmount;

    // Display results
    System.out.printf("Purchase Amount: %.2f\n", amount);
    System.out.printf("Discount: %.2f%%\n", discount * 100);
    System.out.printf("Discount Amount: %.2f\n", discountAmount);
    System.out.printf("Total Price After Discount: %.2f\n",totalPrice);

    // Close scanner
    scanner.close();
    }
}