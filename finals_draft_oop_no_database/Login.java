package finals_draft_oop_no_database;

import java.util.Scanner;

// =================== LOGIN.JAVA ===================
class Login {
    private DAO db;
    private int failedAttempts = 0;

    public Login(DAO db) {
        this.db = db;
    }

    public void loginUser() {
        
        // ayusin input dito 
        Scanner sc = new Scanner(System.in);

        outer: // outer loop
        while (true) {
            System.out.println("\n=== LOGIN ===");

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            if (username.equals("1")) {
                System.out.println("invalid message");
                continue outer;
            }

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.equals("1")) {
                System.out.println("invalid message");
                continue outer;
            }

            User u = db.loginUser(username, password);

            if (u != null) {
                System.out.println("\nLogin successful!");
                if (u.isAdmin())
                    System.out.println("Welcome Admin, " + u.getUsername() + "!");
                else
                    System.out.println("Welcome User, " + u.getUsername() + "!");

                failedAttempts = 0; // reset counter on success
                break;

            } else {
                failedAttempts++;
                System.out.println("Invalid username or password.");
                break;

                //Implement(BruteForce) using failedAttempts
           
                //If too many failures, write error message yada yada
                
                // Save failed login attempt wala pa eh
            }
        }
    }
}
