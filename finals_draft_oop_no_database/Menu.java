package finals_draft_oop_no_database;

import java.util.Scanner;

class Menu {
    public int showMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Sign Up");
        System.out.println("3. Forgot Password");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");

        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }
}

