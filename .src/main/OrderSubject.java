import java.util.List;

public interface OrderSubject {

    void attach(NotificationObserver observer);
    void detach(NotificationObserver observer);
    void notifyObservers();
}

