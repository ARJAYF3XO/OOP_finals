package finals_draft_oop;

import java.util.Scanner;

public class Signup {

    private DAO db;

    public Signup(DAO db) {
        this.db = db;
    }

    // ================= USERNAME VALIDATION =================
    static boolean isSpace(String s) {
        if (s.contains(" ")) {
            System.out.println("Your input contains whitespace characters.");
            return false;
        }
        return true;
    }

    static boolean minLen(String s) {
        if (s.length() < 4) {
            System.out.println("Input must achieve a minimum of 4 letters.");
            return false;
        }
        return true;
    }

    static boolean noSpec(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isLetterOrDigit(s.charAt(i)) && !Character.isWhitespace(s.charAt(i))) {
                count++;
            }
        }
        if (count > 0) {
            System.out.println("Invalid: user input must not contain any special characters.");
            return false;
        }
        return true;
    }

    // ================= EMAIL VALIDATION =================
    static boolean validateEmail(String email) {
        if (email.startsWith("-")) {
            System.out.println("Error: Email cannot start with a hyphen.");
            return false;
        }
        if (!email.contains("@")) {
            System.out.println("Invalid Email: Must contain '@' symbol!");
            return false;
        }
        if (!(email.endsWith(".com") || email.endsWith(".org") || email.endsWith(".net"))) {
            System.out.println("Invalid Email: Must end with '.com', '.org', or '.net'!");
            return false;
        }
        return true;
    }

    // ================= PASSWORD VALIDATION =================
    private static final int MINpassword = 8;
    private static final int MAXpassword = 20;

    static boolean validatePassword(String password) {
        if (password == null || password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return false;
        }

        int len = password.length();
        if (len < MINpassword || len > MAXpassword) {
            System.out.println("Your password must be 8 - 20 characters in length.");
            return false;
        }

        boolean hasUppercase = false;
        boolean hasSpecialChar = false;
        boolean hasNumber = false;

        for (int i = 0; i < len; i++) {
            char pos = password.charAt(i);
            if (Character.isUpperCase(pos)) {
                hasUppercase = true;
            } else if (Character.isDigit(pos)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(pos)) {
                hasSpecialChar = true;
            }
            if (Character.isWhitespace(pos)) {
                System.out.println("Password must not contain whitespace.");
                return false;
            }
        }

        if (!(hasUppercase && hasSpecialChar && hasNumber)) {
            System.out.println("Password invalid. Missing:");
            if (!hasUppercase) System.out.println("- uppercase letter");
            if (!hasSpecialChar) System.out.println("- special character");
            if (!hasNumber) System.out.println("- number");
            return false;
        }

        if (password.equals("1234")) {
            System.out.println("Password too weak: cannot be '1234'.");
            return false;
        }

        return true;
    }

    // ================= SIGNUP FLOW =================
    public void registerUser() {
        Scanner sc = new Scanner(System.in);

        String username;
        while (true) {
            System.out.print("Enter username: ");
            username = sc.nextLine();
            if (minLen(username) && isSpace(username) && noSpec(username)) break;
            System.out.println("Please try again.\n");
        }

        String password;
        while (true) {
            System.out.print("Enter password: ");
            password = sc.nextLine();
            if (validatePassword(password)) break;
            System.out.println("Please try again.\n");
        }

        String email;
        while (true) {
            System.out.print("Enter email: ");
            email = sc.nextLine();
            if (validateEmail(email)) break;
            System.out.println("Please try again.\n");
        }

        String hashed = PasswordHasher.hashPassword(password);
        User u = new Normal_user(0, username, hashed, email);

        if (db.insertUser(u))
            System.out.println("Registration successful!");
        else
            System.out.println("Registration failed.");
    }
}

