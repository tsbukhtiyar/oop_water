package core;

import chain.PurificationReport;
import chain.PurificationStage;
import water.Water;
import water.WaterQualityStandard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 Система очистки воды: хранит этапы по порядку, умеет их добавлять, заменять, переставлять и удалять, после каждого изменения заново связывает их в цепочку и запускает воду через её начало.
 */
public class PurificationSystem {
    private final List<PurificationStage> stages = new ArrayList<>();
    private final WaterQualityStandard standard = new WaterQualityStandard();
    private Water sourceWater;

    public void addStage(PurificationStage stage) {
        stages.add(stage);
        relink();
    }

    /* Подменяет этап другим (так этап «оборачивается» декоратором). */
    public void replaceStage(int index, PurificationStage newStage) {
        stages.set(index, newStage);
        relink();
    }

    public void removeStage(int index) {
        PurificationStage removed = stages.remove(index);
        removed.setNext(null);
        relink();
    }

    public void moveStage(int from, int to) {
        PurificationStage stage = stages.remove(from);
        stages.add(to, stage);
        relink();
    }

    public void clearStages() {
        for (PurificationStage stage : stages) {
            stage.setNext(null);
        }
        stages.clear();
    }

    /* Пропускает исходную воду через цепочку и возвращает отчёт. */
    public PurificationReport run() {
        PurificationReport report = new PurificationReport(sourceWater);
        Water working = sourceWater.copy();
        Water result = stages.isEmpty() ? working : stages.get(0).process(working, report);
        report.setFinalWater(result);
        return report;
    }

    public List<PurificationStage> getStages() { return Collections.unmodifiableList(stages); }

    public PurificationStage getStage(int index) { return stages.get(index); }

    public Water getSourceWater() { return sourceWater; }

    public void setSourceWater(Water sourceWater) { this.sourceWater = sourceWater; }

    public WaterQualityStandard getStandard() { return standard; }

    /** Расставляет ссылки next: этап 1 → этап 2 → ... → последний. */
    private void relink() {
        for (int i = 0; i < stages.size(); i++) {
            PurificationStage next = (i + 1 < stages.size()) ? stages.get(i + 1) : null;
            stages.get(i).setNext(next);
        }
    }
}
