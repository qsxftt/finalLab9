package figures.service;

import figures.exception.EmptyHistoryException;
import figures.exception.StorageException;
import figures.model.CalculationResult;
import figures.model.Circle;
import figures.model.Figure;
import figures.model.FigureType;
import figures.model.Rectangle;
import figures.model.RightTriangle;
import figures.storage.HistoryStorage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FigureService {
    private final List<CalculationResult> history;
    private final HistoryStorage storage;

    public FigureService() {
        this.history = new ArrayList<>();
        this.storage = null;
    }

    public FigureService(HistoryStorage storage) throws StorageException {
        if (storage == null) {
            throw new IllegalArgumentException("Хранилище истории не может быть null");
        }
        this.storage = storage;
        this.history = new ArrayList<>(storage.load());
    }

    public Figure createAndSaveFigure(FigureType type, String color, double... params) throws StorageException {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null");
        }
        int expectedParams = type.getParamPrompts().length;
        if (params == null || params.length != expectedParams) {
            throw new IllegalArgumentException(
                    "Ожидалось параметров: " + expectedParams + ", передано: " + (params == null ? 0 : params.length)
            );
        }

        Figure figure = switch (type) {
            case TRIANGLE -> new RightTriangle(color, params[0], params[1]);
            case RECTANGLE -> new Rectangle(color, params[0], params[1]);
            case CIRCLE -> new Circle(color, params[0]);
        };

        CalculationResult result = new CalculationResult(
                figure.getType(),
                figure.getColor(),
                figure.calculateMainLine(),
                figure.calculateArea()
        );
        history.add(result);
        try {
            persistHistory();
        } catch (StorageException ex) {
            history.remove(history.size() - 1);
            throw ex;
        }
        return figure;
    }

    public List<CalculationResult> getSortedHistory() throws EmptyHistoryException {
        if (history.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пока пуста. Сначала выполните хотя бы один расчет.");
        }
        List<CalculationResult> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        return sorted;
    }

    public void clearHistory() throws StorageException {
        List<CalculationResult> backup = new ArrayList<>(history);
        history.clear();
        try {
            persistHistory();
        } catch (StorageException ex) {
            history.addAll(backup);
            throw ex;
        }
    }

    public int getHistorySize() {
        return history.size();
    }

    private void persistHistory() throws StorageException {
        if (storage != null) {
            storage.save(history);
        }
    }
}
