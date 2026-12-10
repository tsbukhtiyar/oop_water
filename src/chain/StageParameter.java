package chain;

import java.util.Locale;

/* Настраиваемый параметр этапа очистки (с допустимым диапазоном). */
public class StageParameter {
    private final String name;
    private final String unit;
    private final double min;
    private final double max;
    private double value;

    public StageParameter(String name, String unit, double min, double max, double value) {
        this.name = name;
        this.unit = unit;
        this.min = min;
        this.max = max;
        this.value = value;
    }

    public String getName() { return name; }
    public String getUnit() { return unit; }
    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getValue() { return value; }

    public void setValue(double value) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(String.format(Locale.US,
                    "значение должно быть от %.1f до %.1f %s", min, max, unit).trim());
        }
        this.value = value;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s = %.1f %s (допустимо %.1f…%.1f)",
                name, value, unit, min, max).replace("  ", " ");
    }
}
