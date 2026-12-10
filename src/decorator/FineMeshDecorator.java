package decorator;

import chain.PurificationStage;
import chain.StageParameter;
import water.Water;

/* Дополнение «мелкая сетка»: дополнительно задерживает механические примеси. */
public class FineMeshDecorator extends StageDecorator {
    private final StageParameter fineness =
            new StageParameter("Тонкость сетки", "%", 0, 95, 50);

    public FineMeshDecorator(PurificationStage component) {
        super(component);
        addParameter(fineness);
    }

    @Override
    protected Water applyAddon(Water water) {
        double left = 1 - fineness.getValue() / 100;
        water.setMechanicalImpurities(water.getMechanicalImpurities() * left);
        return water;
    }

    @Override
    protected String getAddonName() { return "мелкая сетка"; }

    @Override
    protected String getAddonDescription() { return "дополнительно задерживает взвесь"; }
}
