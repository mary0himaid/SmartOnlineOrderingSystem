import java.util.ArrayList;
import java.util.List;

public class OrderManager implements OrderManagement {

    // Single instance of OrderManager
    private static OrderManager instance;

    // Shared list of orders
    private List<Order> orders;

    // Private constructor

    private OrderManager() {
        orders = new ArrayList<>();
    }

    // Global access point
    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    @Override
    public void createOrder(Order order) {
        orders.add(order);
        System.out.println("Order created with ID: " + order.getOrderId());
    }

    @Override
    public void updateOrderStatus(int 

orderId, String newStatus) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                order.setOrderStatus(newStatus);
                System.out.println(
                    "Order ID " + orderId + " status updated to: " + newStatus
                );
                return;
            }
        }
        System.out.println("Order not found with ID: " + orderId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }
}

