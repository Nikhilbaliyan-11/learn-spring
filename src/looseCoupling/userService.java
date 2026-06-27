package looseCoupling;

public class userService {
    NotificationService notificationService; // object reference
    public userService(NotificationService notificationService) {  // intialization of object
        this.notificationService = notificationService;
    }
    public void notifyUser(String message) {
        notificationService.send("Notification through loose coupling " + message);
    }

}
