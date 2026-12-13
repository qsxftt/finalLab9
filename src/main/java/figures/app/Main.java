package figures.app;

import figures.exception.StorageException;
import figures.service.FigureService;
import figures.storage.HistoryStorage;
import figures.storage.JsonHistoryStorage;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scanner);
        HistoryStorage storage = new JsonHistoryStorage(JsonHistoryStorage.DEFAULT_FILE_PATH);

        FigureService service;
        try {
            service = new FigureService(storage);
        } catch (StorageException ex) {
            System.out.println("Предупреждение при загрузке файла истории: " + ex.getMessage());
            System.out.println("Работа продолжится без загруженной истории.");
            service = new FigureService();
        }

        FigureApplication app = new FigureApplication(input, service);
        app.run();
    }
}
