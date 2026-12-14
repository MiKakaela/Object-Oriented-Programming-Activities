import java.util.Scanner;
public class Canteen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Menu
        String[] items = {
            "Burger",
            "Fries",
            "Spaghetti",
            "Fried Chicken",
            "Iced Tea"
        };
        double[] prices = {
            85.00,
            45.00,
            75.00,
            120.00,
            35.00
        };
        // Variables
        int itemNumber;
        int quantity;
        int totalQuantity = 0;
        double orderAmount;
        double totalAmount = 0;
        double deduction;
        double finalAmount;
        char studentAnswer;
        char orderAgain;
        boolean customerIsStudent = false;
        boolean studentStatusSet = false;

      // Display Menu
        System.out.println("==================================");
        System.out.println("       CAMPUS CANTEEN MENU");
        System.out.println("==================================");

        for (int i = 0; i < items.length; i++) {
            System.out.printf("%d. %-20s $%.2f%n",
                    i + 1, items[i], prices[i]);
        }

        System.out.println("==================================");

        // Ordering Process
        do {
            System.out.print("\nEnter item number: ");
            itemNumber = input.nextInt();
            System.out.print("Enter quantity (1-10): ");
            quantity = input.nextInt();
            System.out.print("Are you a student? (Y/N): ");
            studentAnswer = input.next().toUpperCase().charAt(0);
            // Validate Order
            if (itemNumber < 1 || itemNumber > items.length) {
                System.out.println("Invalid item number!");
                System.out.println("Please try again.");
                continue;
            }
            if (quantity < 1 || quantity > 10) {
                System.out.println("Invalid quantity!");
                System.out.println("Please try again.");
                continue;
            }
            if (studentAnswer != 'Y' && studentAnswer != 'N') {
                System.out.println("Invalid student status!");
                System.out.println("Please try again.");
                continue;
            }
            // Check Consistency of Customer Status
            if (!studentStatusSet) {
                customerIsStudent = (studentAnswer == 'Y');
                studentStatusSet = true;
            } else if (customerIsStudent != (studentAnswer == 'Y')) {
                System.out.println("Student status must remain the same!");
                System.out.println("Please try again.");
                continue;
            }
            // Calculate Order Amount
            orderAmount = prices[itemNumber - 1] * quantity;
            totalAmount += orderAmount;
            totalQuantity += quantity;
            System.out.printf("Order added: %s x %d%n",
                    items[itemNumber - 1], quantity);
            System.out.printf("Order amount: $%.2f%n", orderAmount);
            // Ask for Another Order
            System.out.print("\nDo you want to order again? (Y/N): ");
            orderAgain = input.next().toUpperCase().charAt(0);
            if (orderAgain == 'N') {
                break;
            }
            while (orderAgain != 'Y') {
                System.out.println("Invalid choice!");
                System.out.print("Do you want to order again? (Y/N): ");
                orderAgain = input.next().toUpperCase().charAt(0);
                if (orderAgain == 'N') {
                    break;
                }
            }
        } while (orderAgain == 'Y');
        // Calculate Deduction
        deduction = 0;
        if (customerIsStudent && totalAmount >= 500) {
            deduction = totalAmount * 0.15;
        } else if (customerIsStudent) {
            deduction = totalAmount * 0.10;
        } else if (totalAmount >= 500) {
            deduction = totalAmount * 0.05;
        }
        // Calculate Final Amount
        finalAmount = totalAmount - deduction;
        // Display Final Receipt
        System.out.println("\n==================================");
        System.out.println("          ORDER RECEIPT");
        System.out.println("==================================");
        System.out.println("Total Quantity: " + totalQuantity);
        System.out.printf("Total Amount:   $%.2f%n", totalAmount);
        System.out.printf("Total Deduction: $%.2f%n", deduction);
        System.out.printf("Final Amount:   $%.2f%n", finalAmount);
        System.out.println("==================================");
        System.out.println("     THANK YOU FOR ORDERING!");
        System.out.println("==================================");
        input.close();
    }
}
