public interface PayAndRefund {
    void pay(double amount);
    void refund(double amount);

    default void TransactionInfo(String message) {
        System.out.println("The transaction message is: " + message);
    } 
    
    static double calculateL(double principle, double rate, int years) {
        return (principle * Math.pow(1 + rate / 100, years));  
    }

}