// package com.example.demo;

// import java.util.HashMap;
// import java.util.Map;
// import java.util.Scanner;

// public class BankAppRunner {
//     static Scanner sc = new Scanner(System.in);
//     static Map<String, String> credentials = new HashMap<>();
//     static Map<String, Account> accounts = new HashMap<>();

//     static {
//         credentials.put("admin", "admin123");
//         credentials.put("user1", "pass1");
//         credentials.put("user2", "pass2");
//         accounts.put("user1", new SavingsAccount("user1", 500.0));
//         accounts.put("user2", new SavingsAccount("user2", 200.0));
//     }

//     public static void main(String[] args) {
//         System.out.println("Welcome to the Bank!");
//         boolean running = true;
//         while (running) {
//             String user = mylogin();
//             if (!user.isEmpty()) redirect(user);
//             System.out.println("Continue? Y/N");
//             if (sc.nextLine().equalsIgnoreCase("N")) running = false;
//         }
//         System.out.println("Goodbye!");
//     }

//     private static void redirect(String user) {
//         if (user.equals("admin")) adminDashboard();
//         else customerDashboard(user);
//     }

//     private static void customerDashboard(String user) {
//         Account account = accounts.get(user);
//         boolean active = true;
//         while (active) {
//             System.out.println("\n1. Balance  2. Deposit  3. Deposit+Note  4. Withdraw  5. History  6. Type  7. Logout");
//             switch (sc.nextLine()) {
//                 case "1":
//                     String status = account.getBalance() >= 0 ? "Good standing" : "Overdrawn";
//                     System.out.println("$" + account.getBalance() + " | " + status);
//                     break;
//                 case "2":
//                     System.out.print("Amount: ");
//                     account.deposit(Double.parseDouble(sc.nextLine()));
//                     break;
//                 case "3":
//                     System.out.print("Amount: ");
//                     double amt = Double.parseDouble(sc.nextLine());
//                     System.out.print("Note: ");
//                     account.deposit(amt, sc.nextLine());
//                     break;
//                 case "4":
//                     System.out.print("Amount: ");
//                     account.withdraw(Double.parseDouble(sc.nextLine()));
//                     break;
//                 case "5": account.printStatement(); break;
//                 case "6": System.out.println(account.getAccountType()); break;
//                 case "7": active = false; break;
//                 default:  System.out.println("Invalid option.");
//             }
//         }
//     }

//     private static void adminDashboard() {
//         System.out.println("\n-- Admin Dashboard --");
//         System.out.println("1. View all accounts  2. Logout");
//         switch (sc.nextLine()) {
//             case "1":
//                 for (Map.Entry<String, Account> e : accounts.entrySet())
//                     System.out.println(e.getKey() + " | " + e.getValue().getAccountType() + " | $" + e.getValue().getBalance());
//                 break;
//             case "2": break;
//             default: System.out.println("Invalid option.");
//         }
//     }

//     private static String mylogin() {
//         int attempts = 0;
//         while (attempts < 3) {
//             System.out.println("Enter username and password:");
//             String[] tokens = sc.nextLine().trim().split(" ");
//             if (tokens.length < 2) { attempts++; continue; }
//             if (credentials.containsKey(tokens[0]) && credentials.get(tokens[0]).equals(tokens[1])) {
//                 System.out.println("Login successful.");
//                 return tokens[0];
//             }
//             System.out.println("Invalid. Attempts left: " + (2 - attempts++));
//         }
//         System.out.println("Too many failed attempts.");
//         return "";
//     }
// }
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankAppRunner {
    public static void main(String[] args) {
        SpringApplication.run(BankAppRunner.class, args);
    }
}