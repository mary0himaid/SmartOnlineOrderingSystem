import java.util.List;

     import java.util.List;

public interface OrderManagement {

    void createOrder(Order order);

    void updateOrderStatus(int orderId, String newStatus);

    List<Order> getAllOrders();
}
