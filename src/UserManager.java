import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class UserManager {

    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();

    // --- Creează un user cu ID random și validări ---
    public User createUserFromInput(List<User> existingUsers) {

        // --- Generare ID random unic 1–999 ---
        int id;
        while (true) {
            id = random.nextInt(999) + 1; // generează între 1 și 999

            if (isIdUnique(id, existingUsers)) {
                break; // ID unic -> îl folosim
            }
        }

        System.out.println("Generated user ID: " + id);

        // --- NAME valid ---
        String name;
        while (true) {
            System.out.print("Enter name: ");
            name = scanner.nextLine();

            if (name.matches("[0-9]+")) {
                System.out.println("❌ Name cannot be only numbers!");
            } else if (name.isEmpty()) {
                System.out.println("❌ Name cannot be empty!");
            } else {
                break;
            }
        }

        // --- Age ---
        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        // --- Balance > 0 ---
        double balance;
        while (true) {
            System.out.print("Enter balance: ");
            balance = scanner.nextDouble();

            if (balance <= 0) {
                System.out.println("❌ Trebuie să reîncărcați balanta! (balance trebuie să fie > 0)");
            } else {
                break;
            }
        }

        return new User(id, name, age, balance);
    }

    // --- Verificare unicitate ID ---
    private boolean isIdUnique(int id, List<User> users) {
        for (User u : users) {
            if (u.getId() == id) {
                return false;
            }
        }
        return true;
    }
}
