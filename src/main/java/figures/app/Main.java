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
import figures.storage.JsonHistoryStorage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String AUTHOR_NAME = "Анисимов Данил РИ-250911";

    public static void menu() {
        System.out.println("\nМЕНЮ");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. История расчетов (сортировка)");
        System.out.println("3. Демонстрация работы и исключений");
        System.out.println("4. Очистить историю");
        System.out.println("5. О программе");
        System.out.println("6. Об авторе");
        System.out.println("7. Выход");
        System.out.print("Выберите действие 1-7: ");
    }

    public static void author() {
        System.out.println("\nОб авторе");
        System.out.println("Автор: " + AUTHOR_NAME);
    }

    public static void info() {
        System.out.println("\nИнформация о программе");
        System.out.println("Калькулятор геометрических фигур (итоговый проект).");
        System.out.println("Сборка Maven, сохранение истории в JSON через Jackson.");
        System.out.println("Корневой пакет: figures (подпакеты: app, model, service, storage, exception).");
    }

    public static FigureType chooseFigureType(ConsoleInput input) {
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

    public static void calculate(ConsoleInput input, FigureService service) {
        FigureType selectedType = chooseFigureType(input);

        while (true) {
            String color = input.readToken("Введите цвет фигуры: ");
            try {
                Figure figure = switch (selectedType) {
                    case TRIANGLE -> service.addTriangle(
                            color,
                            input.readDouble(selectedType.getFirstPrompt()),
                            input.readDouble(selectedType.getSecondPrompt())
                    );
                    case RECTANGLE -> service.addRectangle(
                            color,
                            input.readDouble(selectedType.getFirstPrompt()),
                            input.readDouble(selectedType.getSecondPrompt())
                    );
                    case CIRCLE -> service.addCircle(
                            color,
                            input.readDouble(selectedType.getFirstPrompt())
                    );
                };
                System.out.println("Результат: " + figure.getInfo());
                System.out.println("Расчёт сохранён в файл history.json.");
                break;
            } catch (InvalidFigureDimensionException | IllegalArgumentException ex) {
                System.out.println("Ошибка параметров: " + ex.getMessage() + " Попробуйте снова.");
            } catch (StorageException ex) {
                System.out.println("Ошибка записи файла: " + ex.getMessage());
                break;
            }
        }
    }

    public static void showHistory(FigureService service) {
        try {
            List<CalculationResult> sorted = service.getSortedHistory();
            System.out.println("\nИстория расчетов (отсортирована по площади):");
            for (int i = 0; i < sorted.size(); i++) {
                System.out.println((i + 1) + ") " + sorted.get(i).formatResult());
            }
        } catch (EmptyHistoryException ex) {
            System.out.println("\nОбработано проверяемое исключение: " + ex.getMessage());
        }
    }

    public static void clearHistory(FigureService service) {
        try {
            service.clearHistory();
            System.out.println("\nИстория расчетов очищена.");
        } catch (StorageException ex) {
            System.out.println("\nОшибка при очистке истории: " + ex.getMessage());
        }
    }

    public static void demoFigures() {
        System.out.println("\n--- 1. Обычная работа программы ---");
        Figure[] figures = new Figure[4];
        figures[0] = new RightTriangle("Зеленый", 6, 8);
        figures[1] = new Rectangle("Желтый", 3, 4);
        figures[2] = new RightTriangle("Синий", 3, 4);
        figures[3] = new Circle("Оранжевый", 2);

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
    }

    public static void demoExceptions() {
        System.out.println("\n--- 2. Демонстрация обработки исключений ---");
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

    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput(new Scanner(System.in));
        JsonHistoryStorage storage = new JsonHistoryStorage(JsonHistoryStorage.DEFAULT_FILE_PATH);

        FigureService service;
        try {
            service = new FigureService(storage);
            System.out.println("Загружено записей из файла: " + service.getHistorySize());
        } catch (StorageException ex) {
            System.out.println("Не удалось загрузить историю: " + ex.getMessage());
            service = new FigureService();
        }

        boolean isRunning = true;
        while (isRunning) {
            menu();
            int choice = input.readInt();

            switch (choice) {
                case 1 -> calculate(input, service);
                case 2 -> showHistory(service);
                case 3 -> {
                    demoFigures();
                    demoExceptions();
                }
                case 4 -> clearHistory(service);
                case 5 -> info();
                case 6 -> author();
                case 7 -> isRunning = false;
                default -> System.out.println("Нет такого пункта. Введите число от 1 до 7");
            }
        }
    }
}
