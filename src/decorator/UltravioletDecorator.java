package decorator;

import chain.PurificationStage;
import chain.StageParameter;
import water.Water;

/* Дополнение «УФ-лампа»: дополнительно обеззараживает воду, не добавляя химии. */
public class UltravioletDecorator extends StageDecorator {
    private final StageParameter power =
            new StageParameter("Мощность УФ-лампы", "%", 0, 99, 90);

    public UltravioletDecorator(PurificationStage component) {
        super(component);
        addParameter(power);
    }

    @Override
    protected Water applyAddon(Water water) {
        double left = 1 - power.getValue() / 100;
        water.setBacteria(water.getBacteria() * left);
        return water;
    }

    @Override
    protected String getAddonName() { return "УФ-лампа"; }

    @Override
    protected String getAddonDescription() { return "дополнительно уничтожает бактерии"; }
}
