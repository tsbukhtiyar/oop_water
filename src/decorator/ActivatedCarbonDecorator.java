package decorator;

import chain.PurificationStage;
import chain.StageParameter;
import water.Water;

/* Дополнение «угольная вставка»: дополнительно убирает химические вещества. */
public class ActivatedCarbonDecorator extends StageDecorator {
    private final StageParameter power =
            new StageParameter("Мощность угольной вставки", "%", 0, 95, 40);

    public ActivatedCarbonDecorator(PurificationStage component) {
        super(component);
        addParameter(power);
    }

    @Override
    protected Water applyAddon(Water water) {
        double left = 1 - power.getValue() / 100;
        water.setChemicalContaminants(water.getChemicalContaminants() * left);
        return water;
    }

    @Override
    protected String getAddonName() { return "угольная вставка"; }

    @Override
    protected String getAddonDescription() { return "дополнительно убирает химические вещества"; }
}
