package chain;

import water.Water;

/* Корректор pH: приближает кислотность воды к целевому значению. */
public class PhCorrector extends PurificationStage {
    private final StageParameter targetPh =
            new StageParameter("Целевой pH", "", 6, 9, 7.5);
    private final StageParameter strength =
            new StageParameter("Сила коррекции", "%", 0, 100, 100);

    public PhCorrector() {
        addParameter(targetPh);
        addParameter(strength);
    }

    @Override
    public Water applyFilter(Water water) {
        double shift = (targetPh.getValue() - water.getPh()) * strength.getValue() / 100;
        water.setPh(water.getPh() + shift);
        return water;
    }

    @Override
    public String getName() { return "Корректор pH"; }

    @Override
    public String getDescription() { return "приближает кислотность к целевой"; }
}
