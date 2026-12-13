package figures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import figures.exception.EmptyHistoryException;
import figures.exception.InvalidFigureDimensionException;
import figures.exception.StorageException;
import figures.model.CalculationResult;
import figures.model.Circle;
import figures.model.FigureType;
import figures.service.FigureService;
import figures.storage.HistoryStorage;
import figures.storage.JsonHistoryStorage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FigureServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void historyPersistsAcrossRestarts() throws StorageException, EmptyHistoryException {
        Path historyFile = tempDir.resolve("history.json");
        HistoryStorage storage = new JsonHistoryStorage(historyFile);

        FigureService firstSession = new FigureService(storage);
        firstSession.createAndSaveFigure(FigureType.TRIANGLE, "Красный", 3, 4);
        firstSession.createAndSaveFigure(FigureType.RECTANGLE, "Синий", 5, 4);
        firstSession.createAndSaveFigure(FigureType.CIRCLE, "Зеленый", 2);

        assertTrue(Files.exists(historyFile));

        FigureService secondSession = new FigureService(new JsonHistoryStorage(historyFile));
        List<CalculationResult> restored = secondSession.getSortedHistory();

        assertEquals(3, restored.size());
        assertEquals(FigureType.TRIANGLE, restored.get(0).type());
        assertEquals(6.0, restored.get(0).area(), 1e-6);
        assertEquals(FigureType.CIRCLE, restored.get(1).type());
        assertEquals(FigureType.RECTANGLE, restored.get(2).type());
    }

    @Test
    void emptyHistoryThrowsCheckedException() throws StorageException {
        HistoryStorage storage = new JsonHistoryStorage(tempDir.resolve("missing.json"));
        FigureService service = new FigureService(storage);

        assertThrows(EmptyHistoryException.class, service::getSortedHistory);
    }

    @Test
    void invalidDimensionsThrowUncheckedException() {
        assertThrows(InvalidFigureDimensionException.class, () -> new Circle("Белый", 0));
    }
}
