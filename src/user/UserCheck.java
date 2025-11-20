package user;

public class UserCheck {

    public boolean isValidName(String name) {
        if (name == null) return false;
        name = name.trim();
        return name.length() >= 2 && !name.matches("[0-9]+");
    }

    public boolean isValidAge(int age) {
        return age >= 12;
    }

    public boolean isValidBalance(double balance) {
        return balance > 0;
    }
}
