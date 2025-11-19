package finals_draft_oop;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class TimeLockTracker {
    private final Map<String, LocalDateTime> lockedUntil = new HashMap<>();

    public void lockForMinutes(String pseudoName, int minutes) {
        lockedUntil.put(pseudoName, LocalDateTime.now().plusMinutes(minutes));
    }

    public boolean isLocked(String pseudoName) {
        LocalDateTime until = lockedUntil.get(pseudoName);
        return until != null && LocalDateTime.now().isBefore(until);
    }

    public long minutesRemaining(String pseudoName) {
        LocalDateTime until = lockedUntil.get(pseudoName);
        if (until == null) return 0;
        long diff = java.time.Duration.between(LocalDateTime.now(), until).toMinutes();
        return Math.max(diff, 0);
    }
}
