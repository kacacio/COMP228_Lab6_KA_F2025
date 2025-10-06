package lab3_wk5;
import java.util.Scanner;

public class DriverMainClass_KalynnaAcacio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create 3 objects
        BankAccount_KA acc1 = new BankAccount_KA(1001, 1500);
        SavingsAccount_KA acc2 = new SavingsAccount_KA(1002, 2000);
        SavingsAccount_KA acc3 = new SavingsAccount_KA(1003, 500);

        // Run 1: Deposit
        System.out.println("Run 1: Deposit");
        System.out.print("Enter deposit amount: ");
        double depositAmt = sc.nextDouble();
        acc1.deposit(depositAmt);
        System.out.println("New balance: $" + acc1.getBalance());

        // Run 2: Withdraw
        System.out.println("\nRun 2: Withdraw $600");
        acc1.withdraw(600);
        System.out.println("New balance: $" + acc1.getBalance());

        // Run 3: Withdraw too much
        System.out.println("\nRun 3: Withdraw $2500");
        acc1.withdraw(2500);
        System.out.println("Balance after attempt: $" + acc1.getBalance());

        sc.close();
    }
}
