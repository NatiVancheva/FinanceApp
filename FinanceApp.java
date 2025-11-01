public class FinanceApp {
    public static void main(String[] args) {
        CurrentAccount account1 = new CurrentAccount("Maria", 1400.00, "BGN");
        CurrentAccount account2 = new CurrentAccount("Georgi", 2300.00, "USD");
        SavingsAccount account3 = new SavingsAccount("Kris", 3900.00, "EU");
        
        account1.pay(300);
        account1.refund(150);

        account2.pay(2500.00); 
        account2.refund(200);

        account3.pay(1000); 
        account3.refund(500);
        
        PersonAccount[] accounts = {account1, account2, account3};

        for (PersonAccount account : accounts) {
            account.checkBalance();
        }

        double result = PayAndRefund.calculateL(1000, 5, 3);
        System.out.println("\nCompound interest result: " + result);
    }
}