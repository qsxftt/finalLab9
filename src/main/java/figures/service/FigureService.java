package figures.service;

import figures.exception.EmptyHistoryException;
import figures.exception.StorageException;
import figures.model.CalculationResult;
import figures.model.Circle;
import figures.model.Figure;
import figures.model.Rectangle;
import figures.model.RightTriangle;
import figures.storage.JsonHistoryStorage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FigureService {
    private final List<CalculationResult> history;
    private final JsonHistoryStorage storage;

    public FigureService() {
        this.history = new ArrayList<>();
        this.storage = null;
    }

    public FigureService(JsonHistoryStorage storage) throws StorageException {
        if (storage == null) {
            throw new IllegalArgumentException("Хранилище не может быть null");
        }
        this.storage = storage;
        this.history = new ArrayList<>(storage.load());
    }

    public RightTriangle addTriangle(String color, double a, double b) throws StorageException {
        RightTriangle triangle = new RightTriangle(color, a, b);
        saveFigure(triangle, triangle.calculateHypotenuse());
        return triangle;
    }

    public Rectangle addRectangle(String color, double width, double height) throws StorageException {
        Rectangle rectangle = new Rectangle(color, width, height);
        saveFigure(rectangle, rectangle.calculateDiagonal());
        return rectangle;
    }

    public Circle addCircle(String color, double radius) throws StorageException {
        Circle circle = new Circle(color, radius);
        saveFigure(circle, circle.calculateCircumference());
        return circle;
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

    private void saveFigure(Figure figure, double mainLine) throws StorageException {
        CalculationResult result = new CalculationResult(
                figure.getType(),
                figure.getColor(),
                mainLine,
                figure.calculateArea()
        );
        history.add(result);
        try {
            persistHistory();
        } catch (StorageException ex) {
            history.remove(history.size() - 1);
            throw ex;
        }
    }

    private void persistHistory() throws StorageException {
        if (storage != null) {
            storage.save(history);
        }
    }
}
