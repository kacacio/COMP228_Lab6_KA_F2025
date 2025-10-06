package lab3_wk5;

public class SavingsAccount_KA extends BankAccount_KA {

    public SavingsAccount_KA(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < 50) {
            System.out.println("Withdrawal denied. Balance cannot go below $50.");
        } else {
            super.withdraw(amount);
        }
    }
}

