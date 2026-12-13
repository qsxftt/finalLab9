package figures.app;

import figures.exception.EmptyHistoryException;
import figures.exception.InvalidFigureDimensionException;
import figures.exception.StorageException;
import figures.model.CalculationResult;
import figures.model.Circle;
import figures.model.Figure;
import figures.model.FigureType;
import figures.model.Rectangle;
import figures.model.RightTriangle;
import figures.service.FigureService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FigureApplication {
    private static final String AUTHOR_NAME = "Анисимов Данил РИ-250911";
    private static final String[] MENU_ITEMS = {
            "Выполнить расчет",
            "История расчетов (сортировка)",
            "Демонстрация работы и исключений",
            "Очистить историю",
            "О программе",
            "Об авторе",
            "Выход"
    };

    private final ConsoleInput input;
    private final FigureService service;

    public FigureApplication(ConsoleInput input, FigureService service) {
        this.input = input;
        this.service = service;
    }

    public void run() {
        System.out.println("Загружено записей из файла: " + service.getHistorySize());
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            int choice = input.readInt();

            switch (choice) {
                case 1 -> handleCalculate();
                case 2 -> handleHistory();
                case 3 -> handleDemo();
                case 4 -> handleClearHistory();
                case 5 -> printInfo();
                case 6 -> printAuthor();
                case 7 -> isRunning = false;
                default -> System.out.println("Нет такого пункта. Введите число от 1 до " + MENU_ITEMS.length);
            }
        }
    }

    private void printMenu() {
        System.out.println("\nМЕНЮ");
        for (int i = 0; i < MENU_ITEMS.length; i++) {
            System.out.println((i + 1) + ". " + MENU_ITEMS[i]);
        }
        System.out.print("Выберите действие 1-" + MENU_ITEMS.length + ": ");
    }

    private FigureType selectFigureType() {
        FigureType[] types = FigureType.values();
        while (true) {
            System.out.println("\nВыберите фигуру:");
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i].getTitle());
            }
            System.out.print("Ваш выбор: ");
            int typeChoice = input.readInt();
            if (typeChoice >= 1 && typeChoice <= types.length) {
                return types[typeChoice - 1];
            }
            System.out.println("Нет такого пункта. Введите число от 1 до " + types.length);
        }
    }

    private void handleCalculate() {
        FigureType selectedType = selectFigureType();
        String[] prompts = selectedType.getParamPrompts();

        while (true) {
            String color = input.readToken("Введите цвет фигуры: ");
            double[] params = new double[prompts.length];
            for (int i = 0; i < prompts.length; i++) {
                params[i] = input.readDouble(prompts[i]);
            }

            try {
                Figure figure = service.createAndSaveFigure(selectedType, color, params);
                System.out.println("Результат: " + figure.getInfo());
                System.out.println("История автоматически сохранена в JSON.");
                break;
            } catch (InvalidFigureDimensionException | IllegalArgumentException ex) {
                System.out.println("Ошибка параметров: " + ex.getMessage() + " Попробуйте снова.");
            } catch (StorageException ex) {
                System.out.println("Ошибка сохранения файла: " + ex.getMessage());
                break;
            }
        }
    }

    private void handleHistory() {
        try {
            List<CalculationResult> sorted = service.getSortedHistory();
            System.out.println("\nИстория расчетов (отсортирована по площади):");
            for (int i = 0; i < sorted.size(); i++) {
                System.out.println((i + 1) + ") " + sorted.get(i).formatResult());
            }
        } catch (EmptyHistoryException ex) {
            System.out.println("\n" + ex.getMessage());
        }
    }

    private void handleClearHistory() {
        try {
            service.clearHistory();
            System.out.println("\nИстория расчетов очищена и сохранена в JSON.");
        } catch (StorageException ex) {
            System.out.println("\nНе удалось очистить историю: " + ex.getMessage());
        }
    }

    private void handleDemo() {
        System.out.println("\n--- 1. Полиморфизм и сортировка фигур ---");
        Figure[] figures = {
                new RightTriangle("Зеленый", 6, 8),
                new Rectangle("Желтый", 3, 4),
                new RightTriangle("Синий", 3, 4),
                new Circle("Оранжевый", 2)
        };

        Arrays.sort(figures);
        for (Figure figure : figures) {
            System.out.println(figure.getInfo());
        }

        List<CalculationResult> demoResults = new ArrayList<>();
        demoResults.add(new CalculationResult(FigureType.TRIANGLE, "Зеленый", 10.0, 24.0));
        demoResults.add(new CalculationResult(FigureType.RECTANGLE, "Желтый", 5.0, 12.0));
        demoResults.add(new CalculationResult(FigureType.CIRCLE, "Оранжевый", 2 * Math.PI * 2, Math.PI * 4));
        Collections.sort(demoResults);
        System.out.println("\nЗаписи (record) после сортировки:");
        for (CalculationResult item : demoResults) {
            System.out.println(item.formatResult());
        }

        System.out.println("\n--- 2. Демонстрация исключений ---");
        try {
            Double.parseDouble("abc");
        } catch (NumberFormatException ex) {
            System.out.println("[NumberFormatException] Неверный формат числа: " + ex.getMessage());
        }

        try {
            new RightTriangle("", 3, 4);
        } catch (IllegalArgumentException ex) {
            System.out.println("[IllegalArgumentException] " + ex.getMessage());
        }

        FigureService emptyService = new FigureService();
        try {
            emptyService.getSortedHistory();
        } catch (EmptyHistoryException ex) {
            System.out.println("[EmptyHistoryException] " + ex.getMessage());
        }

        try {
            new Circle("Красный", -5);
        } catch (InvalidFigureDimensionException ex) {
            System.out.println("[InvalidFigureDimensionException] " + ex.getMessage());
        }
    }

    private void printInfo() {
        System.out.println("\nИнформация о программе");
        System.out.println("Калькулятор геометрических фигур (ЛР 2-8, итоговый проект).");
        System.out.println("Сборка Maven, хранение истории расчётов в JSON через Jackson.");
        System.out.println("Пакеты: app, model, service, storage, exception.");
    }

    private void printAuthor() {
        System.out.println("\nОб авторе");
        System.out.println("Автор: " + AUTHOR_NAME);
    }
}
