public class CashPayment implements PaymentStrategy {

    
    public CashPayment() {
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using Cash.");
    }
}
