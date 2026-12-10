package core;

import chain.ChemicalFilter;
import chain.DisinfectionStage;
import chain.MechanicalFilter;
import chain.PhCorrector;
import chain.PurificationStage;
import chain.Softener;
import decorator.ActivatedCarbonDecorator;
import decorator.FineMeshDecorator;
import decorator.StageDecorator;
import decorator.UltravioletDecorator;

import java.util.ArrayList;
import java.util.List;

/* Фабрика: создаёт этапы и декораторы по номеру из меню. */
public final class StageFactory {
    private static final String[] STAGE_TITLES = {
            "Механический фильтр — задерживает песок, ил, взвесь",
            "Сорбционный фильтр — убирает химические загрязнения",
            "Хлорирование — убивает бактерии (но добавляет химию и снижает pH)",
            "Корректор pH — приближает кислотность к целевой",
            "Умягчитель — снижает жёсткость воды"
    };

    private static final String[] DECORATOR_TITLES = {
            "Угольная вставка — дополнительно убирает химические вещества",
            "УФ-лампа — дополнительно уничтожает бактерии",
            "Мелкая сетка — дополнительно задерживает взвесь"
    };

    private StageFactory() {
    }

    public static String[] getStageTitles() { return STAGE_TITLES.clone(); }

    public static String[] getDecoratorTitles() { return DECORATOR_TITLES.clone(); }

    public static PurificationStage createStage(int type) {
        switch (type) {
            case 0: return new MechanicalFilter();
            case 1: return new ChemicalFilter();
            case 2: return new DisinfectionStage();
            case 3: return new PhCorrector();
            case 4: return new Softener();
            default: throw new IllegalArgumentException("Неизвестный тип этапа: " + type);
        }
    }

    public static StageDecorator createDecorator(int type, PurificationStage stage) {
        switch (type) {
            case 0: return new ActivatedCarbonDecorator(stage);
            case 1: return new UltravioletDecorator(stage);
            case 2: return new FineMeshDecorator(stage);
            default: throw new IllegalArgumentException("Неизвестный тип дополнения: " + type);
        }
    }

    /** Типовая цепочка: механика → химия → обеззараживание. */
    public static List<PurificationStage> createDefaultChain() {
        List<PurificationStage> chain = new ArrayList<>();
        chain.add(createStage(0));
        chain.add(createStage(1));
        chain.add(createStage(2));
        return chain;
    }
}
