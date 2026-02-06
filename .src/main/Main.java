
public class Main {
    public static void main(String[] args) {

        // Singleton Pattern: OrderManager
        OrderManager orderManager = OrderManager.getInstance();

        // Strategy Pattern: Pricing
        PricingStrategy standardPricing = new StandardPricingStrategy();
        PricingStrategy percentagePricing = new PercentagePricingStrategy(10); // 10% discount
        PricingStrategy fixedPricing = new 

FixedAmountPricingStrategy(20);     // $20 discount

        // Strategy + Factory: Payment
        PaymentStrategy cashPayment = new CashPayment();
        PaymentStrategy cardPayment = new CardPayment("1234-5678-9012-3456", "12/28");
        PaymentStrategy walletPayment = new DigitalWalletPayment("WALLET-001");

        // Observer Pattern: Notification
        NotificationObserver emailObserver = 

new EmailNotification("user@example.com");
        NotificationObserver appObserver = new AppNotification("MaryamUser");

        // Create Orders
        Order order1 = new Order(101, 200.0, standardPricing, cashPayment);
        Order order2 = new Order(102, 250.0, percentagePricing, cardPayment);
        Order order3 = new Order(103, 300.0, fixedPricing, walletPayment);

        // Attach notifications
        order1.attach(emailObserver);
        order1.attach(appObserver);

        order2.attach(emailObserver);

        order2.attach(appObserver);

        order3.attach(emailObserver);
        order3.attach(appObserver);

        // Register orders in OrderManager (Singleton)
        orderManager.createOrder(order1);
        orderManager.createOrder(order2);
        orderManager.createOrder(order3);

        // Execute Pricing
        System.out.println("Order 101 Total Price: " + order1.calculateTotalPrice());
        System.out.println("Order 102 Total Price: " + order2.calculateTotalPrice());
        System.out.println("Order 103 Total Price: " + order3.calculateTotalPrice());


        // Execute Payment
        order1.processPayment();
        order2.processPayment();
        order3.processPayment();

        // Update Order Status and Notify
        order1.setOrderStatus("Confirmed");
        order2.setOrderStatus("Shipped");
        order3.setOrderStatus("Completed");

        
        // Update OrderManager
        orderManager.updateOrderStatus(101, "Delivered");
        orderManager.updateOrderStatus(102, "Delivered");
    }
}
