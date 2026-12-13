package figures.model;

public enum FigureType {
    TRIANGLE(
            "Прямоугольный треугольник",
            "гипотенуза",
            "Расчёт гипотенузы",
            "Введите первый катет: ",
            "Введите второй катет: "
    ),
    RECTANGLE(
            "Прямоугольник",
            "диагональ",
            "Расчёт диагонали",
            "Введите ширину: ",
            "Введите высоту: "
    ),
    CIRCLE(
            "Круг",
            "длина окружности",
            "Расчёт длины окружности",
            "Введите радиус: "
    );

    private final String title;
    private final String lineName;
    private final String actionTitle;
    private final String[] paramPrompts;

    FigureType(String title, String lineName, String actionTitle, String... paramPrompts) {
        this.title = title;
        this.lineName = lineName;
        this.actionTitle = actionTitle;
        this.paramPrompts = paramPrompts;
    }

    public String getTitle() {
        return title;
    }

    public String getLineName() {
        return lineName;
    }

    public String getActionTitle() {
        return actionTitle;
    }

    public String[] getParamPrompts() {
        return paramPrompts.clone();
    }
}
