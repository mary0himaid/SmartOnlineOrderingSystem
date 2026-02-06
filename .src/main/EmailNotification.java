public class EmailNotification implements NotificationObserver {

    private String emailAddress;

    public EmailNotification(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void update(String orderStatus) {
        System.out.println(

            "Email sent to " + emailAddress + 
            " with order status: " + orderStatus
        );
    }
}
