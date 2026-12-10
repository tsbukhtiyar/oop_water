package ui;

import chain.PurificationReport;
import chain.PurificationStage;
import chain.StageParameter;
import chain.StepResult;
import core.PurificationSystem;
import core.StageFactory;
import decorator.StageDecorator;
import water.Water;
import water.WaterQualityStandard;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/* Интерактивное консольное меню: пункты выбираются цифрами. */
public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final PurificationSystem system = new PurificationSystem();

    public ConsoleMenu() {
        system.setSourceWater(createPreset(1));
    }

    public void run() {
        boolean working = true;
        while (working) {
            printMenu();
            int choice = readInt("Ваш выбор: ", 0, 11);
            System.out.println();
            switch (choice) {
                case 1: showSystem(); break;
                case 2: setSourceWater(); break;
                case 3: addStage(); break;
                case 4: addDecorator(); break;
                case 5: configureStageMenu(); break;
                case 6: toggleStage(); break;
                case 7: moveStage(); break;
                case 8: removeStage(); break;
                case 9: buildDefaultChain(); break;
                case 10: runPurification(); break;
                case 11: showStandard(); break;
                case 0: working = false; break;
                default: break;
            }
        }
        System.out.println("До свидания!");
    }

    // ---------- меню ----------

    private void printMenu() {
        System.out.println();
        System.out.println(" 1. Показать исходную воду и цепочку очистки");
        System.out.println(" 2. Задать исходную (загрязнённую) воду");
        System.out.println(" 3. Добавить этап очистки в конец цепочки");
        System.out.println(" 4. Добавить дополнение (декоратор) к этапу");
        System.out.println(" 5. Настроить параметры этапа");
        System.out.println(" 6. Включить / выключить этап");
        System.out.println(" 7. Переместить этап");
        System.out.println(" 8. Удалить этап");
        System.out.println(" 9. Собрать типовую цепочку (3 этапа)");
        System.out.println("10. Запустить очистку");
        System.out.println("11. Показать нормы качества воды");
        System.out.println(" 0. Выход");
    }

    private void showSystem() {
        System.out.println("Исходная вода:");
        System.out.println(system.getSourceWater().describe());
        System.out.println();
        System.out.println("Цепочка очистки (вода идёт сверху вниз):");
        printStages();
    }

    private void printStages() {
        List<PurificationStage> stages = system.getStages();
        if (stages.isEmpty()) {
            System.out.println("  (цепочка пуста — добавьте этапы пунктом 3 или 9)");
            return;
        }
        for (int i = 0; i < stages.size(); i++) {
            PurificationStage stage = stages.get(i);
            String state = stage.isEnabled() ? "вкл" : "ВЫКЛ";
            System.out.println("  " + (i + 1) + ". [" + state + "] " + stage.getName());
            System.out.println("       " + stage.getDescription());
            for (StageParameter parameter : stage.getParameters()) {
                System.out.println("       • " + parameter);
            }
        }
    }

    private void setSourceWater() {
        System.out.println("Какая вода поступает на очистку?");
        System.out.println("  1. Речная вода");
        System.out.println("  2. Колодезная вода");
        System.out.println("  3. Промышленные стоки");
        System.out.println("  4. Ввести свои значения");
        System.out.println("  0. Отмена");
        int choice = readInt("Ваш выбор: ", 0, 4);
        if (choice == 0) {
            return;
        }
        Water water;
        if (choice == 4) {
            water = new Water(
                    readDouble("Механические примеси, мг/л (0…1000): ", 0, 1000),
                    readDouble("Химические вещества, мг/л (0…100): ", 0, 100),
                    readDouble("Бактерии, КОЕ/мл (0…100000): ", 0, 100000),
                    readDouble("pH (0…14): ", 0, 14),
                    readDouble("Жёсткость, мг-экв/л (0…50): ", 0, 50));
        } else {
            water = createPreset(choice);
        }
        system.setSourceWater(water);
        System.out.println("Исходная вода задана:");
        System.out.println(water.describe());
    }

    private Water createPreset(int number) {
        switch (number) {
            case 1: return new Water(120, 3.0, 5000, 7.8, 9.0);
            case 2: return new Water(15, 1.2, 800, 6.0, 12.0);  
            default: return new Water(60, 15.0, 2000, 4.5, 15.0); 
        }
    }

    private void addStage() {
        String[] titles = StageFactory.getStageTitles();
        System.out.println("Какой этап добавить в конец цепочки?");
        for (int i = 0; i < titles.length; i++) {
            System.out.println("  " + (i + 1) + ". " + titles[i]);
        }
        System.out.println("  0. Отмена");
        int choice = readInt("Ваш выбор: ", 0, titles.length);
        if (choice == 0) {
            return;
        }
        PurificationStage stage = StageFactory.createStage(choice - 1);
        system.addStage(stage);
        System.out.println("Этап добавлен: " + stage.getName() + " (№" + system.getStages().size() + ")");
        if (askYesNo("Настроить его параметры сейчас?")) {
            configureStage(stage);
        }
    }

    private void addDecorator() {
        int index = chooseStageIndex("К какому этапу добавить дополнение?");
        if (index < 0) {
            return;
        }
        String[] titles = StageFactory.getDecoratorTitles();
        System.out.println("Какое дополнение добавить?");
        for (int i = 0; i < titles.length; i++) {
            System.out.println("  " + (i + 1) + ". " + titles[i]);
        }
        System.out.println("  0. Отмена");
        int choice = readInt("Ваш выбор: ", 0, titles.length);
        if (choice == 0) {
            return;
        }
        StageDecorator decorator = StageFactory.createDecorator(choice - 1, system.getStage(index));
        system.replaceStage(index, decorator);
        System.out.println("Теперь этап №" + (index + 1) + ": " + decorator.getName());
        if (askYesNo("Настроить параметры этапа сейчас?")) {
            configureStage(decorator);
        }
    }

    private void configureStageMenu() {
        int index = chooseStageIndex("Параметры какого этапа настроить?");
        if (index >= 0) {
            configureStage(system.getStage(index));
        }
    }

    private void configureStage(PurificationStage stage) {
        while (true) {
            List<StageParameter> parameters = stage.getParameters();
            System.out.println();
            System.out.println("Параметры этапа «" + stage.getName() + "»:");
            for (int i = 0; i < parameters.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + parameters.get(i));
            }
            System.out.println("  0. Назад");
            int choice = readInt("Какой параметр изменить: ", 0, parameters.size());
            if (choice == 0) {
                return;
            }
            StageParameter parameter = parameters.get(choice - 1);
            double value = readDouble("Новое значение «" + parameter.getName() + "»: ",
                    -1_000_000, 1_000_000);
            try {
                parameter.setValue(value);
                System.out.println("Готово.");
            } catch (IllegalArgumentException e) {
                System.out.println("Не удалось изменить: " + e.getMessage() + ".");
            }
        }
    }

    private void toggleStage() {
        int index = chooseStageIndex("Какой этап включить/выключить?");
        if (index < 0) {
            return;
        }
        PurificationStage stage = system.getStage(index);
        stage.setEnabled(!stage.isEnabled());
        System.out.println("Этап «" + stage.getName() + "» теперь "
                + (stage.isEnabled() ? "включён" : "выключен (вода проходит через него без очистки)") + ".");
    }

    private void moveStage() {
        int index = chooseStageIndex("Какой этап переместить?");
        if (index < 0) {
            return;
        }
        int count = system.getStages().size();
        int position = readInt("Новая позиция (1…" + count + "): ", 1, count);
        system.moveStage(index, position - 1);
        System.out.println("Этап перемещён. Новый порядок:");
        printStages();
    }

    private void removeStage() {
        int index = chooseStageIndex("Какой этап удалить?");
        if (index < 0) {
            return;
        }
        String name = system.getStage(index).getName();
        system.removeStage(index);
        System.out.println("Этап «" + name + "» удалён.");
    }

    private void buildDefaultChain() {
        if (!system.getStages().isEmpty()
                && !askYesNo("Текущая цепочка будет заменена. Продолжить?")) {
            return;
        }
        system.clearStages();
        for (PurificationStage stage : StageFactory.createDefaultChain()) {
            system.addStage(stage);
        }
        System.out.println("Типовая цепочка собрана:");
        printStages();
    }

    private void runPurification() {
        PurificationReport report = system.run();
        WaterQualityStandard standard = system.getStandard();

        System.out.println("ХОД ОЧИСТКИ");
        System.out.println("Исходная вода:");
        System.out.println("    " + report.getInitialWater().toShortString());
        if (report.getSteps().isEmpty()) {
            System.out.println();
            System.out.println("Цепочка пуста — вода не очищалась.");
        }
        List<StepResult> steps = report.getSteps();
        for (int i = 0; i < steps.size(); i++) {
            StepResult step = steps.get(i);
            System.out.println();
            System.out.println("Этап " + (i + 1) + ": " + step.getStageName()
                    + (step.isPerformed() ? "" : "  [ВЫКЛЮЧЕН — пропущен]"));
            System.out.println("    было : " + step.getBefore().toShortString());
            System.out.println("    стало: " + step.getAfter().toShortString());
        }

        Water result = report.getFinalWater();
        System.out.println();
        System.out.println(result.describe());
        System.out.println();
        System.out.println("Показателей в норме: " + standard.calculateScore(result) + " %");
        List<String> violations = standard.getViolations(result);
        if (violations.isEmpty()) {
            System.out.println("Вода соответствует нормам питьевой воды!");
        } else {
            System.out.println("Вода НЕ соответствует нормам. Нарушения:");
            for (String violation : violations) {
                System.out.println("  - " + violation);
            }
            System.out.println("Подсказка: добавьте этапы или дополнения, измените параметры или порядок этапов.");
        }
    }

    private void showStandard() {
        System.out.println("Нормы питьевой воды:");
        System.out.println(system.getStandard().describe());
    }

    private int chooseStageIndex(String question) {
        if (system.getStages().isEmpty()) {
            System.out.println("Цепочка пуста — сначала добавьте этап (пункт 3 или 9).");
            return -1;
        }
        System.out.println(question);
        printStages();
        int choice = readInt("Номер этапа (0 — отмена): ", 0, system.getStages().size());
        return choice - 1;
    }

    private boolean askYesNo(String question) {
        System.out.println(question);
        return readInt("  1 — да, 2 — нет: ", 1, 2) == 1;
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("нет ввода");
        }
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(readLine());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Введите целое число от " + min + " до " + max + ".");
        }
    }

    private double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(readLine().replace(',', '.'));
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Введите число от " + String.format(Locale.US, "%.1f", min)
                    + " до " + String.format(Locale.US, "%.1f", max) + ".");
        }
    }
}
