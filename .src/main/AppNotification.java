public class AppNotification implements NotificationObserver {

    private String username;

    public AppNotification(String username) {
        this.username = username;
    }

    @Override
    public void update(String orderStatus) {

        System.out.println(
            "In-app notification sent to user " + username + 
            " with order status: " + orderStatus
        );
    }
}

