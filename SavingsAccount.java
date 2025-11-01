public class SavingsAccount extends PersonAccount {
    public SavingsAccount(String owner, double balance, String currency) {
        super(owner, balance, currency);
    }
    @Override
    public void pay (double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment.");
        }
        System.out.println("Payments are restricted!");
        TransactionInfo(getOwner());
    }
}