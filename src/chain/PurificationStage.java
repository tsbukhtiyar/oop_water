package chain;

import water.Water;

import java.util.ArrayList;
import java.util.List;

/*
 Базовый класс этапа очистки.
 Паттерн «Цепочка ответственности»: этап — это обработчик (Handler).
 Он обрабатывает воду и сам передаёт её следующему обработчику (next).
 Паттерн «Декоратор»: этот же класс — «Компонент», который оборачивают декораторы (см. пакет decorator).
 */
public abstract class PurificationStage {
    private PurificationStage next;
    private boolean enabled = true;
    private final List<StageParameter> parameters = new ArrayList<>();

    /** Связывает этап со следующим. Возвращает следующий — можно строить цепочку a.setNext(b).setNext(c). */
    public PurificationStage setNext(PurificationStage next) {
        this.next = next;
        return next;
    }

    public PurificationStage getNext() { return next; }

    /*
     Шаблонный метод цепочки: обработать воду (если этап включён), записать шаг в отчёт и передать воду дальше.
     */
    public final Water process(Water water, PurificationReport report) {
        Water before = water.copy();
        Water result = enabled ? applyFilter(water) : water;
        report.addStep(new StepResult(getName(), enabled, before, result.copy()));
        if (next != null) {
            return next.process(result, report);
        }
        return result;
    }

    /* Сама очистка: изменяет показатели воды. Реализуют конкретные этапы. */
    public abstract Water applyFilter(Water water);

    public abstract String getName();

    public abstract String getDescription();

    protected void addParameter(StageParameter parameter) { parameters.add(parameter); }

    public List<StageParameter> getParameters() { return new ArrayList<>(parameters); }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
