package finals_draft_oop_no_database;

import java.util.Scanner;

class Forget_pass {
    private DAO db;

    public Forget_pass(DAO db) {
        this.db = db;
    }

    public void resetPassword() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== FORGOT PASSWORD ===");

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your new password: ");
        String newPassword = sc.nextLine();

        if (db.resetPassword(email, newPassword))
            System.out.println("Password updated successfully!");
        else
            System.out.println("Email not found or update failed.");
    }
}
