import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class BankAppRunner {
    static Scanner sc;
    static Map<String, String> map;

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

            if (map.containsKey(user) && map.get(user).equals(pass)) {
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
        sc = new Scanner(System.in);
        map = new HashMap<String, String>();
        map.put("admin", "admin123");
        map.put("user1", "pass1");
        map.put("user2", "pass2");
    }
}