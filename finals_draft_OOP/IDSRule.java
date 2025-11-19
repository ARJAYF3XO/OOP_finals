package finals_draft_oop;

import java.util.LinkedList;

public abstract class IDSRule {
    protected final IDSConfig config;

    protected IDSRule(IDSConfig config) {
        this.config = config;
    }

    // Return a RuleResult describing action or null if no action
    public abstract RuleResult check(LinkedList<LoginAttempt> attempts, String pseudoComputerName);
}