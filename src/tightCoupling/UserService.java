package tightCoupling;

public class UserService {
    NotificationService1 notificationService = new NotificationService1();
    public void notifyUser(String message) {
        System.out.println("Notification :"+message);
    }

}
