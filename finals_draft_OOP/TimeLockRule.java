package finals_draft_oop;

import java.util.LinkedList;

public class TimeLockRule extends IDSRule {
    public TimeLockRule(IDSConfig config) { super(config); }

    @Override
    public RuleResult check(LinkedList<LoginAttempt> attempts, String pseudoComputerName) {
        int failedForPC = 0;
        for (LoginAttempt a : attempts) {
            if (a.getPseudoComputerName().equalsIgnoreCase(pseudoComputerName) && !a.isSuccess()) {
                failedForPC++;
            }
        }
        if (failedForPC >= config.attemptsBeforeTimeLock) {
            return new RuleResult(RuleResult.Action.TIMELOCK,
                    "Too many failed attempts. Try again in " + config.timeLockMinutes + " minutes.");
        }
        return new RuleResult(RuleResult.Action.NONE, "");
    }
}
