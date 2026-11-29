

public class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.02;
    }

    @Override
    public void displayAccount() {
        System.out.println("Account Type: Current Account");
        super.displayAccount();
        System.out.println("Interest: " + calculateInterest());
    }
}