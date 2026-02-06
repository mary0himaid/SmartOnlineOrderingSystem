public class CardPayment implements PaymentStrategy {

    
    private String cardNumber;
    private String expiryDate;

    
    public CardPayment(String cardNumber, String expiryDate) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    
    @Override
    public void pay(double amount) {
        System.out.println(
            "Paying " + amount + " using Credit Card (Card Number: " + cardNumber + ")."
        );
    }
}
