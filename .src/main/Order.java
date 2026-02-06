
import java.util.ArrayList;
import java.util.List;

// Order class acting as entity for all scenarios
public class Order {

    private int orderId;                     // Unique order ID
    private double basePrice;                // Base price for pricing strategies
    private String orderStatus;              // Current order status
    private List<NotificationObserver> observers; // Observers for notifications

    private PaymentStrategy paymentStrategy; // Payment strategy for the order
    private PricingStrategy pricingStrategy; // Pricing strategy for the order

    // Constructor for orders with pricing & payment strategies
    public Order(int orderId, double basePrice, PricingStrategy pricingStrategy, PaymentStrategy paymentStrategy) {
        this.orderId = orderId;
        this.basePrice = basePrice;
        this.pricingStrategy = pricingStrategy;
        this.paymentStrategy = paymentStrategy;
        this.orderStatus = "Created";
        this.observers = new ArrayList<>();
    }

    // Constructor for orders without pricing/payment (simpler usage)
    public Order(int orderId) {
        this.orderId = orderId;
        this.basePrice = 0;
        this.orderStatus = "Created";
        this.observers = new ArrayList<>();
    }


    // --- Order ID ---
    public int getOrderId() { return orderId; }

    // --- Order Status ---
    public String getOrderStatus() { return orderStatus; }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        notifyObservers();
    }

    // --- Pricing ---
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double calculateTotalPrice() {

        if (pricingStrategy != null) {
            return pricingStrategy.calculatePrice(basePrice);
        } else {
            return basePrice;
        }
    }

    // --- Payment ---
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment() {
        if (paymentStrategy != null) {
            paymentStrategy.pay(calculateTotalPrice());
        } else {

            System.out.println("No payment strategy set for order ID: " + orderId);
        }
    }

    // --- Observer / Notification ---
    public void attach(NotificationObserver observer) {
        observers.add(observer);
    }

    public void detach(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (NotificationObserver observer : observers) {
            observer.update(orderStatus);
        }
    }

}
