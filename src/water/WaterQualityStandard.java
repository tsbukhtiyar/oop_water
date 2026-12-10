package water;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WaterQualityStandard {
    private static final int CHECKED_PARAMETERS = 5;

    private final double maxMechanicalImpurities = 1.5;
    private final double maxChemicalContaminants = 0.5;
    private final double maxBacteria = 50;
    private final double minPh = 6.5;
    private final double maxPh = 8.5;
    private final double maxHardness = 7.0;

    public List<String> getViolations(Water water) {
        List<String> violations = new ArrayList<>();
        if (water.getMechanicalImpurities() > maxMechanicalImpurities) {
            violations.add(String.format(Locale.US, "Механические примеси %.2f мг/л (норма до %.1f)",
                    water.getMechanicalImpurities(), maxMechanicalImpurities));
        }
        if (water.getChemicalContaminants() > maxChemicalContaminants) {
            violations.add(String.format(Locale.US, "Химические вещества %.2f мг/л (норма до %.1f)",
                    water.getChemicalContaminants(), maxChemicalContaminants));
        }
        if (water.getBacteria() > maxBacteria) {
            violations.add(String.format(Locale.US, "Бактерии %.1f КОЕ/мл (норма до %.0f)",
                    water.getBacteria(), maxBacteria));
        }
        if (water.getPh() < minPh || water.getPh() > maxPh) {
            violations.add(String.format(Locale.US, "pH %.2f (норма %.1f–%.1f)",
                    water.getPh(), minPh, maxPh));
        }
        if (water.getHardness() > maxHardness) {
            violations.add(String.format(Locale.US, "Жёсткость %.2f мг-экв/л (норма до %.1f)",
                    water.getHardness(), maxHardness));
        }
        return violations;
    }

    public boolean isDrinkable(Water water) {
        return getViolations(water).isEmpty();
    }

    public int calculateScore(Water water) {
        int passed = CHECKED_PARAMETERS - getViolations(water).size();
        return passed * 100 / CHECKED_PARAMETERS;
    }

    public String describe() {
        return String.format(Locale.US,
                "    Механические примеси : не более %.1f мг/л%n"
              + "    Химические вещества  : не более %.1f мг/л%n"
              + "    Бактерии             : не более %.0f КОЕ/мл%n"
              + "    Кислотность (pH)     : от %.1f до %.1f%n"
              + "    Жёсткость            : не более %.1f мг-экв/л",
                maxMechanicalImpurities, maxChemicalContaminants, maxBacteria,
                minPh, maxPh, maxHardness);
    }
}
