public class PaymentFactory {

    public static PaymentStrategy createPaymentMethod(String type) {

        if (type.equalsIgnoreCase("CASH")) {
            return new CashPayment();

        } else if (type.equalsIgnoreCase("CARD")) {
            return new CardPayment("1234-5678-9012-3456", "12/28");

        } else if (type.equalsIgnoreCase("WALLET")) {
            return new DigitalWalletPayment("WALLET-001");

        } else {
            throw new IllegalArgumentException("Invalid payment method type");
        }
    }
}
