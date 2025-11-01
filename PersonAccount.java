public abstract class PersonAccount implements PayAndRefund {
    private String owner;
    private double balance;
    private String currency;

    public PersonAccount(String owner, double balance, String currency) {
        if (owner == null) {
            throw new IllegalArgumentException("Invalid owner!");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative!");
        }
        this.owner = owner;
        this.balance = balance;
        this.currency = currency;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void checkBalance() {
        System.out.println(owner + " balance: " + balance + " " + currency);
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a positive amount");
        }
        balance += amount;
        System.out.println(owner + " refunded " + balance + " " + currency);
        TransactionInfo(owner);
    }
}