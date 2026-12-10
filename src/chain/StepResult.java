package chain;

import water.Water;

/* Что сделал один этап: название, выполнялся ли, вода до и после. */
public class StepResult {
    private final String stageName;
    private final boolean performed;
    private final Water before;
    private final Water after;

    public StepResult(String stageName, boolean performed, Water before, Water after) {
        this.stageName = stageName;
        this.performed = performed;
        this.before = before;
        this.after = after;
    }

    public String getStageName() { return stageName; }
    public boolean isPerformed() { return performed; }
    public Water getBefore() { return before; }
    public Water getAfter() { return after; }
}
