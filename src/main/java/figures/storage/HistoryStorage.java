package figures.storage;

import figures.exception.StorageException;
import figures.model.CalculationResult;

import java.util.List;

public interface HistoryStorage {
    List<CalculationResult> load() throws StorageException;

    void save(List<CalculationResult> history) throws StorageException;
}
