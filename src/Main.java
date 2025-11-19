import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        UserManager userManager = new UserManager();
        List<User> users = new ArrayList<>();

        System.out.println("=== CREATE 5 USERS ===");

        for (int i = 0; i < 5; i++) {
            System.out.println("\nCreating user #" + (i + 1));
            User user = userManager.createUserFromInput(users);
            users.add(user);
        }

        System.out.println("\n=== USERS CREATED ===");
        for (User u : users) {
            System.out.println(u);
        }
    }
}
