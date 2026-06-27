package looseCoupling;

public class emailNotification implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending notification through loose coupling " + message);
    }


}
