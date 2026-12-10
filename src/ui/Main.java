package ui;

import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        try {
            new ConsoleMenu().run();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Ввод завершён. Выход из программы.");
        }
    }
}
