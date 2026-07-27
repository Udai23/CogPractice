import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class BankAppRunner {
    static Scanner sc = new Scanner(System.in);
    static Map<String, String> credentials = new HashMap<>();
    static Map<String, Account> accounts = new HashMap<>();
    

    public BankAppRunner() {
    }

    public static void main(String[] args) {
        printMessage("Welcome!");
        String user = mylogin();
        if (user != null) {
            printMessage("Welcome, " + user + "!");
        } else {
            printMessage("Too many failed attempts. Goodbye.");
        }
    }

    private static void printMessage(String message) {
        System.out.println(message);
    }

    private static String mylogin() {
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.println("Enter username and password separated by a space:");
            String input = sc.nextLine().trim();
            String[] allInput = input.split(" ");

            if (allInput.length < 2) {
                System.out.println("Invalid input. Please enter both username and password.");
                attempts++;
                continue;
            }

            String user = allInput[0];
            String pass = allInput[1];

            if (credentials.containsKey(user) && credentials.get(user).equals(pass)) {
                System.out.println("Login successful.");
                return user;
            } else {
                attempts++;
                System.out.println("Invalid username or password. Attempts remaining: " + (maxAttempts - attempts));
            }
        }
        return null;
    }

    static {
        credentials.put("admin", "admin123");
        credentials.put("user1", "pass1");
        credentials.put("user2", "pass2");
        credentials.put("user3", "pass3");
        
    }
}