package finals_draft_oop_no_database;

import java.util.Scanner;

class Signup {
    private DAO db;

    public Signup(DAO db) {
        this.db = db;
    }

    public void registerUser() {
        Scanner sc = new Scanner(System.in);

        outer: //  outer loop
        while (true) {
            System.out.println("\n=== SIGN UP ===");

            System.out.print("Enter username");
            String username = sc.nextLine();

           // 1 yung error
            if (username.equals("1")) {
                System.out.println("invalid message");
                continue outer; 
            }

            System.out.print("Enter password");
            String password = sc.nextLine();

            if (password.equals("1")) {
                System.out.println("inavalid message");
                continue outer;
            }

            System.out.print("Enter email");
            String email = sc.nextLine();

            if (email.equals("1")) {
                System.out.println("invalid message");
                continue outer;
            }

            // create and insert user pag valid na
            User u = new Normal_user(0, username, password, email);

            if (db.insertUser(u)) {
                System.out.println("Registration successful!");
            } else {
                System.out.println("Registration failed.");
            }

            
                break; // exit 
            
        }

        System.out.println("Returning to main menu...");
    }
}
