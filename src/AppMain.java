import tightCoupling.NotificationService1;
import tightCoupling.UserService;
import looseCoupling.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class AppMain {
    public static void main(String[] args) {
        // tight coupling
      UserService userService = new UserService();
      userService.notifyUser("Hello");

      // loose coupling
        looseCoupling.NotificationService emailService = new emailNotification();
        looseCoupling.userService userService1 = new looseCoupling.userService(emailService);
        userService1.notifyUser("Hello");





    }
}