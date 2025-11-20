package user;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class UserManager {

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();
    private final UserCheck validator = new UserCheck();

    // === Creare User cu ID random + validări ===
    public User createUserFromInput(List<User> existingUsers) {

        int id = generateUniqueId(existingUsers);

        String name = readValidName();
        int age = readValidAge();
        double balance = readValidBalance();

        return new User(id, name, age, balance);
    }

    // ----------------- METODE AJUTĂTOARE -------------------

    private int generateUniqueId(List<User> users) {
        int id;
        while (true) {
            id = random.nextInt(999) + 1;
            if (isIdUnique(id, users)) {
                System.out.println("✔ ID generat: " + id);
                return id;
            }
            System.out.println("⚠ ID deja există, generăm altul...");
        }
    }

    private String readValidName() {
        while (true) {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            if (validator.isValidName(name)) {
                System.out.println("✔ Name accepted");
                return name.trim();
            }
            System.out.println("❌ Invalid name!");
        }
    }

    private int readValidAge() {
        while (true) {
            System.out.print("Enter age: ");
            try {
                int age = Integer.parseInt(scanner.nextLine());
                if (validator.isValidAge(age)) {
                    System.out.println("✔ Age accepted");
                    return age;
                }
                System.out.println("❌ Minimum age is 12!");
            } catch (Exception e) {
                System.out.println("❌ Enter a valid number!");
            }
        }
    }

    private double readValidBalance() {
        while (true) {
            System.out.print("Enter balance: ");
            try {
                double b = Double.parseDouble(scanner.nextLine());
                if (validator.isValidBalance(b)) {
                    System.out.println("✔ Balance accepted");
                    return b;
                }
                System.out.println("❌ Invalid balance!");
            } catch (Exception e) {
                System.out.println("❌ Enter a valid number!");
            }
        }
    }

    private boolean isIdUnique(int id, List<User> users) {
        for (User u : users) {
            if (u.getId() == id) return false;
        }
        return true;
    }

    public User getUserById(int id, List<User> users) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }
}
