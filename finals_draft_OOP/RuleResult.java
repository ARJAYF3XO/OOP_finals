package finals_draft_oop;

public class RuleResult {
    public enum Action {
        NONE,
        TIMELOCK,
        BRUTE_FORCE_BLOCK
    }
    private final Action action;
    private final String reason;

    public RuleResult(Action action, String reason) {
        this.action = action;
        this.reason = reason;
    }

    public Action getAction() { return action; }
    public String getReason() { return reason; }
}
