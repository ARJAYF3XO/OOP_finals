package finals_draft_oop;

import java.io.*;
import java.util.LinkedList;

public class Logger {
    private final File logFile;
    private final File failedAttemptsFile;

    public Logger(String logPath, String failedPath) {
        this.logFile = new File(logPath);
        this.failedAttemptsFile = new File(failedPath);
    }

    public synchronized void logAttempt(LoginAttempt attempt) {
        appendLine(logFile, attempt.toString());
    }

    public synchronized void saveFailedAttempts(LinkedList<LoginAttempt> attempts, String pseudoComputerName) {
        appendLine(failedAttemptsFile, "=== Failed attempts for pc=" + pseudoComputerName + " ===");
        for (LoginAttempt a : attempts) {
            if (a.getPseudoComputerName().equals(pseudoComputerName) && !a.isSuccess()) {
                appendLine(failedAttemptsFile, a.toString());
            }
        }
        appendLine(failedAttemptsFile, "=== End ===");
    }

    private void appendLine(File f, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Log write error: " + e.getMessage());
        }
    }
}
