package myPackage;
import java.util.*;

public class Bank {
    private data userData = new data();
    Scanner sc = new Scanner(System.in);
    Random random = new Random();

    // Method to send money
    public void sendMoney(double amount) {
        if (userData.balance <= userData.MIN_BALANCE) {
            System.out.println("Payment Failed (Insufficient Balance)");
            return;
        }

        if (userData.dailySpent + amount > userData.DAILY_LIMIT) {
            System.out.println("Payment Failed (Overlimit)");
            return;
        }

        if (amount > userData.balance - userData.MIN_BALANCE) {
            System.out.println("Payment Failed (Not enough balance after keeping minimum balance)");
            return;
        }

        // OTP verification
        int otp = 1000 + random.nextInt(9000);
        System.out.println("OTP sent to receiver: " + otp);
        System.out.print("Enter OTP to confirm transaction: ");
        int enteredOtp = sc.nextInt();

        if (enteredOtp == otp) {
            userData.balance -= amount;
            userData.dailySpent += amount;
            System.out.println("Transaction Successful! Sent Rs." + amount);
            System.out.println("Remaining Balance: Rs." + userData.balance);
        } else {
            System.out.println("Transaction Failed (Wrong OTP)");
        }
    }

    // Method to check balance
    public void checkBalance() {
        System.out.println("Your current balance: Rs." + userData.balance);
    }
    
}

