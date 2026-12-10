package decorator;

import chain.PurificationStage;
import chain.StageParameter;
import water.Water;

import java.util.List;

/*
 Базовый декоратор этапа очистки (паттерн «Декоратор»).
 Декоратор сам является этапом (наследует PurificationStage), поэтому спокойно встаёт в цепочку на место обычного этапа. Внутри он хранит оборачиваемый этап
 component): сначала выполняет его очистку, затем добавляет свою. Декораторы можно вкладывать друг в друга.
 */
public abstract class StageDecorator extends PurificationStage {
    private final PurificationStage component;

    protected StageDecorator(PurificationStage component) {
        this.component = component;
        this.component.setNext(null);
        setEnabled(component.isEnabled());
    }

    public PurificationStage getComponent() { return component; }

    @Override
    public final Water applyFilter(Water water) {
        Water result = component.applyFilter(water);
        return applyAddon(result);                  
    }

    protected abstract Water applyAddon(Water water);

    protected abstract String getAddonName();

    protected abstract String getAddonDescription();

    @Override
    public final String getName() { return component.getName() + " + " + getAddonName(); }

    @Override
    public final String getDescription() {
        return component.getDescription() + "; дополнение: " + getAddonDescription();
    }

    @Override
    public List<StageParameter> getParameters() {
        List<StageParameter> all = component.getParameters();
        all.addAll(super.getParameters());
        return all;
    }
}
