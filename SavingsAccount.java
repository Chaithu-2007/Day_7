

public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.04;
    }

    @Override
    public void displayAccount() {
        System.out.println("Account Type: Savings Account");
        super.displayAccount();
        System.out.println("Interest: " + calculateInterest());
    }
}