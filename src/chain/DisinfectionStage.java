package chain;

import water.Water;

/*
 Хлорирование: уничтожает бактерии, но побочно добавляет химию
 и немного снижает pH. Поэтому дозу и место этапа в цепочке нужно подбирать.
 */
public class DisinfectionStage extends PurificationStage {
    private final StageParameter chlorineDose =
            new StageParameter("Доза хлора", "мг/л", 0, 10, 1.0);

    public DisinfectionStage() {
        addParameter(chlorineDose);
    }

    @Override
    public Water applyFilter(Water water) {
        double dose = chlorineDose.getValue();
        water.setBacteria(water.getBacteria() * Math.exp(-2 * dose));
        water.setChemicalContaminants(water.getChemicalContaminants() + 0.2 * dose);
        water.setPh(water.getPh() - 0.15 * dose);
        return water;
    }

    @Override
    public String getName() { return "Хлорирование"; }

    @Override
    public String getDescription() { return "уничтожает бактерии (но добавляет химию и снижает pH)"; }
}
