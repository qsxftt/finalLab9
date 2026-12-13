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
        return type.getActionTitle()
                + " (" + type.getTitle() + ", цвет: " + color + "): "
                + type.getLineName() + " = " + mainLine
                + ", площадь = " + area;
    }
}
