package figures.model;

public enum FigureType {
    TRIANGLE("Прямоугольный треугольник", "гипотенуза", "Введите первый катет: ", "Введите второй катет: "),
    RECTANGLE("Прямоугольник", "диагональ", "Введите ширину: ", "Введите высоту: "),
    CIRCLE("Круг", "длина окружности", "Введите радиус: ");

    private final String title;
    private final String lineName;
    private final String firstPrompt;
    private final String secondPrompt;

    FigureType(String title, String lineName, String firstPrompt) {
        this(title, lineName, firstPrompt, "");
    }

    FigureType(String title, String lineName, String firstPrompt, String secondPrompt) {
        this.title = title;
        this.lineName = lineName;
        this.firstPrompt = firstPrompt;
        this.secondPrompt = secondPrompt;
    }

    public String getTitle() {
        return title;
    }

    public String getLineName() {
        return lineName;
    }

    public String getFirstPrompt() {
        return firstPrompt;
    }

    public String getSecondPrompt() {
        return secondPrompt;
    }
}
