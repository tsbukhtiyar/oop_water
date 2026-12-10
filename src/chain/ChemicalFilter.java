package chain;

import water.Water;

/* Сорбционный фильтр (активированный уголь): убирает химические загрязнения. */
public class ChemicalFilter extends PurificationStage {
    private final StageParameter efficiency =
            new StageParameter("Эффективность", "%", 0, 95, 70);

    public ChemicalFilter() {
        addParameter(efficiency);
    }

    @Override
    public Water applyFilter(Water water) {
        double left = 1 - efficiency.getValue() / 100;
        water.setChemicalContaminants(water.getChemicalContaminants() * left);
        return water;
    }

    @Override
    public String getName() { return "Сорбционный фильтр"; }

    @Override
    public String getDescription() { return "убирает химические загрязнения"; }
}
