public class CurrentAccount extends PersonAccount {
    public CurrentAccount(String owner, double balance, String currency) {
        super(owner, balance, currency);
    }

    @Override
    public void pay (double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment.");
        }

        if (getBalance() >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Successfully payment.");
            System.out.println(getOwner() + " balance: " + getBalance() + " " + getCurrency());
            TransactionInfo(getOwner());
        } else {
            System.out.println("The transaction failed.");
            TransactionInfo(getOwner());
        }
    }
}