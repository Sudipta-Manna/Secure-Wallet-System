import myPackage.Bank;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank wallet = new Bank(); // object of Bank class

        while (true) {
            System.out.println("\n--- Secure Wallet Menu ---");
            System.out.println("1. Send Money");
            System.out.println("2. Check Balance");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            // Check if input is an integer
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next(); // clear the invalid input
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to send: ");
                    // Validate double input
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount! Try again.");
                        sc.next(); // clear the invalid input
                        break;
                    }
                    double amt = sc.nextDouble();
                    wallet.sendMoney(amt);
                    break;

                case 2:
                    wallet.checkBalance();
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}
