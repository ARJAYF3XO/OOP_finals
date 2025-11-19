package finals_draft_oop;

import java.util.Scanner;

public class Menu {

    public int showMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Sign Up");
        System.out.println("3. Forgot Password");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");

        String input = sc.nextLine().trim();  // ✅ read as string

        try {
            return Integer.parseInt(input);   // ✅ safely parse to int
        } catch (NumberFormatException e) {
            return -1;   // return invalid choice if not a number
        }
    }
}
