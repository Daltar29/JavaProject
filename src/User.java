public class User {

    // --- Atribuire informatii  ---
    private int id;
    private String name;
    private int age;
    private double balance;


    public User(int id, String name, int age, double balance) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getBalance() {
        return balance;
    }

    // --- Setters ---
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // --- Metodă utilă ---
    public void updateBalance(double amount) {
        this.balance += amount;
    }

    // --- Afisare obiect ---
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", balance=" + balance +
                '}';
    }
}
