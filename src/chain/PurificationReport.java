package chain;

import water.Water;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Отчёт о прохождении воды по всей цепочке. */
public class PurificationReport {
    private final Water initialWater;
    private final List<StepResult> steps = new ArrayList<>();
    private Water finalWater;

    public PurificationReport(Water initialWater) {
        this.initialWater = initialWater.copy();
    }

    public void addStep(StepResult step) { steps.add(step); }
    public void setFinalWater(Water finalWater) { this.finalWater = finalWater; }

    public Water getInitialWater() { return initialWater; }
    public Water getFinalWater() { return finalWater; }
    public List<StepResult> getSteps() { return Collections.unmodifiableList(steps); }
}
