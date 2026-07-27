import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class BankAppRunner {
   static Scanner sc;
   static Map<String, String> map;

   public BankAppRunner() {
   }

   public static void main(String[] var0) {
      printMessage("Welcome!");
      String var1 = mylogin();
      printMessage("Welcome " + var1);
   }

   private static void printMessage(String var0) {
      System.out.println(var0);
   }

   private static String mylogin() {
      System.out.println("Please enter your username and your password");
      String input = sc.nextLine();
      String[] allInput = input.split(" ");
      String pass = allInput[1];
      String user = allInput[0];
      if (map.containsKey(user) && ((String) map.get(user)).equals(pass)) {
         System.out.println("Login successful");
         return user;
      } else {
         System.out.println("Invalid username or password");
         return null;
      }
   }

   static {
      sc = new Scanner(System.in);
      //map = new HashMap<><String, String>();
      map.put("admin", "admin123");
      map.put("user2", "pass2");
      map.put("user1", "pass1");
   }
}