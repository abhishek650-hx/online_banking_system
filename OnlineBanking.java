import java.util.*;

class Account {
    private String username;
    private String password;
    private double balance;

    public Account(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited successfully! New Balance: ₹" + balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining Balance: ₹" + balance);
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }

    public void transfer(Account receiver, double amount) {
        if (withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Transferred ₹" + amount + " to " + receiver.getUsername());
        }
    }
}

public class OnlineBanking {
    private static Scanner sc = new Scanner(System.in);
    private static HashMap<String, Account> accounts = new HashMap<>();
    private static Account currentUser = null;

    public static void main(String[] args) {
        while (true) {
            if (currentUser == null) {
                showHomeMenu();
            } else {
                showUserMenu();
            }
        }
    }

 
    public static void showHomeMenu() {
        System.out.println("\n===== ONLINE BANKING SYSTEM =====");
        System.out.println("1. Sign Up (Create Account)");
        System.out.println("2. Sign In");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> signup();
            case 2 -> signin();
            case 3 -> {
                System.out.println("Thank you for using Online Banking. Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice! Try again.");
        }
    }

    
    public static void signup() {
        System.out.print("Enter username: ");
        String username = sc.next();
        if (accounts.containsKey(username)) {
            System.out.println("Username already exists! Try a different one.");
            return;
        }

        System.out.print("Enter password: ");
        String password = sc.next();
        System.out.print("Enter initial deposit: ");
        double amount = sc.nextDouble();

        Account newAcc = new Account(username, password, amount);
        accounts.put(username, newAcc);
        System.out.println("Account created successfully!");
    }

    
    public static void signin() {
        System.out.print("Enter username: ");
        String username = sc.next();
        System.out.print("Enter password: ");
        String password = sc.next();

        Account acc = accounts.get(username);
        if (acc != null && acc.checkPassword(password)) {
            currentUser = acc;
            System.out.println("Login successful! Welcome, " + username + "!");
        } else {
            System.out.println("Invalid credentials! Try again.");
        }
    }


    public static void showUserMenu() {
        System.out.println("\n===== Welcome, " + currentUser.getUsername() + " =====");
        System.out.println("1. View Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Close Account");
        System.out.println("6. Sign Out");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Current Balance: ₹" + currentUser.getBalance());
            case 2 -> deposit();
            case 3 -> withdraw();
            case 4 -> transfer();
            case 5 -> closeAccount();
            case 6 -> signout();
            default -> System.out.println("Invalid choice! Try again.");
        }
    }

   
    public static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        currentUser.deposit(amount);
    }

    public static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        currentUser.withdraw(amount);
    }

    public static void transfer() {
        System.out.print("Enter receiver's username: ");
        String receiverName = sc.next();
        Account receiver = accounts.get(receiverName);

        if (receiver == null) {
            System.out.println("Receiver account not found!");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();
        currentUser.transfer(receiver, amount);
    }

    public static void closeAccount() {
        System.out.print("Are you sure you want to close your account? (yes/no): ");
        String confirm = sc.next();
        if (confirm.equalsIgnoreCase("yes")) {
            accounts.remove(currentUser.getUsername());
            System.out.println("Account closed successfully!");
            currentUser = null;
        } else {
            System.out.println("Account not closed.");
        }
    }

    public static void signout() {
        System.out.println("Signed out successfully!");
        currentUser = null;
    }
}
