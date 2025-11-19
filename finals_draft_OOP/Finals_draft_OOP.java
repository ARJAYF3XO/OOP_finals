package finals_draft_oop;

import java.util.LinkedList;
import java.util.Scanner;

public class Finals_draft_OOP {
    public static void main(String[] args) {
        DAO db = new DAO();
        BlockedUsers blocked = new BlockedUsers("blocked.txt");
        Logger logger = new Logger("log.txt", "failed_attempts.txt");
        IDSConfig config = new IDSConfig();
        TimeLockRule timeLockRule = new TimeLockRule(config);
        BruteForceRule bruteForceRule = new BruteForceRule(config);
        TimeLockTracker timeLockTracker = new TimeLockTracker();

        LinkedList<LoginAttempt> attempts = new LinkedList<>();
        Signup signup = new Signup(db);
        Forget_pass forget = new Forget_pass(db);
        Menu menu = new Menu();
        Scanner sc = new Scanner(System.in);

        // Outer loop: lets user re-enter pseudo computer name
        while (true) {
            System.out.print("\nEnter pseudo computer name: ");
            String pcName = sc.nextLine().trim().toLowerCase();

            // Inner loop: menu for this pseudo name
            while (true) {
                if (blocked.isBlocked(pcName)) {
                    System.out.println("Error: blocked");
                    break; // go back to outer loop to enter new pseudo name
                }
                if (timeLockTracker.isLocked(pcName)) {
                    long mins = timeLockTracker.minutesRemaining(pcName);
                    System.out.println("Too many failed attempts. Try again in " + mins + " minutes");
                    break; // go back to outer loop to enter new pseudo name
                }

                int choice = menu.showMenu();
                switch (choice) {
                    case 1:
                        Login login = new Login(db, attempts, logger, timeLockRule, bruteForceRule,
                                                blocked, timeLockTracker, config, pcName);
                        login.loginUser();
                        break;
                    case 2:
                        signup.registerUser();
                        break;
                    case 3:
                        forget.resetPassword();
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        return; // end whole program
                    default:
                        System.out.println("Invalid choice, try again.");
                }
            }
        }
    }
}
