package chain;

import water.Water;

/* Умягчитель (ионный обмен): снижает жёсткость воды. */
public class Softener extends PurificationStage {
    private final StageParameter efficiency =
            new StageParameter("Эффективность", "%", 0, 95, 60);

    public Softener() {
        addParameter(efficiency);
    }

    @Override
    public Water applyFilter(Water water) {
        double left = 1 - efficiency.getValue() / 100;
        water.setHardness(water.getHardness() * left);
        return water;
    }

    @Override
    public String getName() { return "Умягчитель"; }

    @Override
    public String getDescription() { return "снижает жёсткость воды"; }
}
