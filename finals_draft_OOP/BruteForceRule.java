package finals_draft_oop;

import java.util.LinkedList;

public class BruteForceRule extends IDSRule {
    public BruteForceRule(IDSConfig config) { super(config); }

    @Override
    public RuleResult check(LinkedList<LoginAttempt> attempts, String pseudoComputerName) {
        int failedForPC = 0;
        for (LoginAttempt a : attempts) {
            if (a.getPseudoComputerName().equalsIgnoreCase(pseudoComputerName) && !a.isSuccess()) {
                failedForPC++;
            }
        }
        if (failedForPC >= config.attemptsBeforeBruteForce) {
            return new RuleResult(RuleResult.Action.BRUTE_FORCE_BLOCK,
                    "Brute force detected. Pseudo computer name is blocked.");
        }
        return new RuleResult(RuleResult.Action.NONE, "");
    }
}
