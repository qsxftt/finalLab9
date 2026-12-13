package figures.storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import figures.exception.StorageException;
import figures.model.CalculationResult;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonHistoryStorage implements HistoryStorage {
    public static final String DEFAULT_FILE_PATH = "history.json";

    private final Path filePath;
    private final ObjectMapper objectMapper;

    public JsonHistoryStorage(String filePath) {
        this(Path.of(filePath));
    }

    public JsonHistoryStorage(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("Путь к файлу не может быть null");
        }
        this.filePath = filePath;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public Path getFilePath() {
        return filePath;
    }

    @Override
    public List<CalculationResult> load() throws StorageException {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }
        try {
            String content = Files.readString(filePath, StandardCharsets.UTF_8).trim();
            if (content.isEmpty()) {
                return new ArrayList<>();
            }
            List<CalculationResult> loaded = objectMapper.readValue(content, new TypeReference<>() {
            });
            return new ArrayList<>(loaded);
        } catch (IOException ex) {
            throw new StorageException("Не удалось прочитать историю из файла: " + filePath, ex);
        }
    }

    @Override
    public void save(List<CalculationResult> history) throws StorageException {
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            objectMapper.writeValue(filePath.toFile(), history);
        } catch (IOException ex) {
            throw new StorageException("Не удалось сохранить историю в файл: " + filePath, ex);
        }
    }
}
