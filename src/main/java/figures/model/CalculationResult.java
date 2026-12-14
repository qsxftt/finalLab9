package figures.model;

public record CalculationResult(
        FigureType type,
        String color,
        double mainLine,
        double area
) implements Comparable<CalculationResult> {
    @Override
    public int compareTo(CalculationResult other) {
        return Double.compare(this.area, other.area);
    }

    public String formatResult() {
        String actionText = switch (type) {
            case TRIANGLE -> "Расчёт гипотенузы";
            case RECTANGLE -> "Расчёт диагонали";
            case CIRCLE -> "Расчёт длины окружности";
        };
        return actionText + " (" + type.getTitle() + ", цвет: " + color + "): "
                + type.getLineName() + " = " + mainLine + ", площадь = " + area;
    }
}
