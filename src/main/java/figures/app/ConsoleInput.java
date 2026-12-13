package figures.app;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner не может быть null");
        }
        this.scanner = scanner;
    }

    public int readInt() {
        String raw = scanner.next();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.next();
            try {
                return Double.parseDouble(raw);
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка ввода (NumberFormatException): '" + raw + "' не является числом. Повторите попытку.");
            }
        }
    }

    public String readToken(String prompt) {
        System.out.print(prompt);
        return scanner.next();
    }
}
