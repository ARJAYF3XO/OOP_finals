package finals_draft_oop;

import java.time.LocalDateTime;

public class LoginAttempt {
    private final String username;
    private final String pseudoComputerName;
    private final boolean success;
    private final LocalDateTime timestamp;
    private final String message;

    public LoginAttempt(String username, String pseudoComputerName, boolean success, String message) {
        this.username = username;
        this.pseudoComputerName = pseudoComputerName;
        this.success = success;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getUsername() { return username; }
    public String getPseudoComputerName() { return pseudoComputerName; }
    public boolean isSuccess() { return success; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "[" + timestamp + "] pc=" + pseudoComputerName + " user=" + username +
               " success=" + success + " msg=" + message;
    }
}
