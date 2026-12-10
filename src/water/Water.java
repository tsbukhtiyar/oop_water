package water;

import java.util.Locale;

/*
 Вода и её показатели качества.
 Объект изменяемый: каждый этап очистки правит показатели, поэтому
 Перед запуском система работает с копией (см. copy()).
 */
public class Water {
    private double mechanicalImpurities;
    private double chemicalContaminants;
    private double bacteria;
    private double ph;
    private double hardness;

    public Water(double mechanicalImpurities, double chemicalContaminants,
                 double bacteria, double ph, double hardness) {
        setMechanicalImpurities(mechanicalImpurities);
        setChemicalContaminants(chemicalContaminants);
        setBacteria(bacteria);
        setPh(ph);
        setHardness(hardness);
    }

    public Water copy() {
        return new Water(mechanicalImpurities, chemicalContaminants, bacteria, ph, hardness);
    }

    public double getMechanicalImpurities() { return mechanicalImpurities; }
    public double getChemicalContaminants() { return chemicalContaminants; }
    public double getBacteria() { return bacteria; }
    public double getPh() { return ph; }
    public double getHardness() { return hardness; }

    public void setMechanicalImpurities(double value) { this.mechanicalImpurities = Math.max(0, value); }
    public void setChemicalContaminants(double value) { this.chemicalContaminants = Math.max(0, value); }
    public void setBacteria(double value) { this.bacteria = Math.max(0, value); }
    public void setPh(double value) { this.ph = Math.min(14, Math.max(0, value)); }
    public void setHardness(double value) { this.hardness = Math.max(0, value); }

    public String toShortString() {
        return String.format(Locale.US,
                "взвесь %.2f | химия %.2f | бактерии %.1f | pH %.2f | жёсткость %.2f",
                mechanicalImpurities, chemicalContaminants, bacteria, ph, hardness);
    }

    public String describe() {
        return String.format(Locale.US,
                "    Механические примеси : %.2f мг/л%n"
              + "    Химические вещества  : %.2f мг/л%n"
              + "    Бактерии             : %.1f КОЕ/мл%n"
              + "    Кислотность (pH)     : %.2f%n"
              + "    Жёсткость            : %.2f мг-экв/л",
                mechanicalImpurities, chemicalContaminants, bacteria, ph, hardness);
    }
}
