package finals_draft_oop;

import java.util.LinkedList;
import java.util.Scanner;

public class Login {
    private final DAO db;
    private final LinkedList<LoginAttempt> attempts;
    private final Logger logger;
    private final TimeLockRule timeLockRule;
    private final BruteForceRule bruteForceRule;
    private final BlockedUsers blockedUsers;
    private final TimeLockTracker timeLockTracker;
    private final IDSConfig config;
    private final String pcName;

    public Login(DAO db,
                 LinkedList<LoginAttempt> attempts,
                 Logger logger,
                 TimeLockRule timeLockRule,
                 BruteForceRule bruteForceRule,
                 BlockedUsers blockedUsers,
                 TimeLockTracker timeLockTracker,
                 IDSConfig config,
                 String pcName) {
        this.db = db;
        this.attempts = attempts;
        this.logger = logger;
        this.timeLockRule = timeLockRule;
        this.bruteForceRule = bruteForceRule;
        this.blockedUsers = blockedUsers;
        this.timeLockTracker = timeLockTracker;
        this.config = config;
        this.pcName = pcName.toLowerCase(); // normalize once
    }

    // ===== Validators with messages =====
    private static final int MIN_USERNAME = 4;
    private static final int MIN_PASSWORD = 8;
    private static final int MAX_PASSWORD = 20;

    private String validateUsername(String s) {
        if (s == null) return "Username cannot be empty.";
        s = s.trim();
        if (s.isEmpty()) return "Username cannot be empty.";
        if (s.length() < MIN_USERNAME) return "Username must be at least " + MIN_USERNAME + " characters.";
        if (s.contains(" ")) return "Username must not contain spaces.";
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                return "Username must contain only letters and numbers.";
            }
        }
        return null; // valid
    }

    private String validatePassword(String password) {
        if (password == null) return "Password cannot be empty.";
        int len = password.length();
        if (len < MIN_PASSWORD) return "Password must be at least " + MIN_PASSWORD + " characters.";
        if (len > MAX_PASSWORD) return "Password must be at most " + MAX_PASSWORD + " characters.";
        boolean hasUppercase = false, hasSpecialChar = false, hasNumber = false;
        for (int i = 0; i < len; i++) {
            char c = password.charAt(i);
            if (Character.isWhitespace(c)) return "Password must not contain spaces.";
            if (Character.isUpperCase(c)) hasUppercase = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecialChar = true;
        }
        if (!hasUppercase) return "Password must contain at least one uppercase letter.";
        if (!hasNumber) return "Password must contain at least one number.";
        if (!hasSpecialChar) return "Password must contain at least one special character (e.g., !@#$%).";
        if ("1234".equals(password)) return "Password is too weak.";
        return null; // valid
    }

    // ===== Input helpers (avoid fragile loops) =====
    private String promptValidUsername(Scanner sc) {
        while (true) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            String error = validateUsername(username);
            if (error == null) return username.trim();
            System.out.println(error + "\n");
        }
    }

    private String promptValidPassword(Scanner sc) {
        while (true) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            String error = validatePassword(password);
            if (error == null) return password;
            System.out.println(error + "\n");
        }
    }

    // ===== Login Flow =====
    public void loginUser() {
        Scanner sc = new Scanner(System.in);

        String username = promptValidUsername(sc);
        String password = promptValidPassword(sc);

        String hashed = PasswordHasher.hashPassword(password);
        User u = db.loginUser(username, hashed);

        boolean success = (u != null);
        String msg = success ? "Login successful" : "Invalid username or password";

        if (success) {
            System.out.println("\nLogin successful!");
            if (u.isAdmin()) System.out.println("Welcome Admin, " + u.getUsername() + "!");
            else System.out.println("Welcome User, " + u.getUsername() + "!");
        } else {
            System.out.println("Invalid username or password.");
        }

        // Record attempt first
        LoginAttempt attempt = new LoginAttempt(username, pcName, success, msg);
        attempts.add(attempt);
        logger.logAttempt(attempt);

        // IDS checks AFTER recording
        if (!success) {
            boolean blockedTriggered = false;
            boolean timelockTriggered = false;

            // Check brute force first (block overrides timelock)
            RuleResult bfRes = bruteForceRule.check(attempts, pcName);
            if (bfRes.getAction() == RuleResult.Action.BRUTE_FORCE_BLOCK) {
                blockedUsers.block(pcName);
                logger.saveFailedAttempts(attempts, pcName);
                System.out.println("blocked");
                blockedTriggered = true;
            }

            // Check timelock second
            RuleResult tlRes = timeLockRule.check(attempts, pcName);
            if (tlRes.getAction() == RuleResult.Action.TIMELOCK) {
                timeLockTracker.lockForMinutes(pcName, config.timeLockMinutes);
                
                timelockTriggered = true;
            }

            // Decide next step (both may trigger; block takes priority)
            if (blockedTriggered || timelockTriggered) {
                return;
            }
        }
    }
}
