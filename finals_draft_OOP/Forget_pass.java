package finals_draft_oop;

import java.util.Scanner;

public class Forget_pass {

    private DAO db;

    public Forget_pass(DAO db) {
        this.db = db;
    }

    public void resetPassword() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your new password: ");
        String newPassword = sc.nextLine();

        String hashed = PasswordHasher.hashPassword(newPassword);

        if (db.resetPassword(email, hashed))
            System.out.println("Password updated successfully!");
        else
            System.out.println("Email not found or update failed.");
    }
}
