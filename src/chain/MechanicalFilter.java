package chain;

import water.Water;

/* Механический фильтр: задерживает песок, ил, взвесь. */
public class MechanicalFilter extends PurificationStage {
    private final StageParameter efficiency =
            new StageParameter("Эффективность", "%", 0, 95, 80);

    public MechanicalFilter() {
        addParameter(efficiency);
    }

    @Override
    public Water applyFilter(Water water) {
        double left = 1 - efficiency.getValue() / 100;
        water.setMechanicalImpurities(water.getMechanicalImpurities() * left);
        return water;
    }

    @Override
    public String getName() { return "Механический фильтр"; }

    @Override
    public String getDescription() { return "задерживает песок, ил и взвешенные частицы"; }
}
