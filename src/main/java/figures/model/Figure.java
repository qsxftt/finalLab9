package figures.model;

import java.util.Objects;

public abstract class Figure implements Comparable<Figure> {
    private FigureType type;
    private String color;

    public Figure(FigureType type, String color) {
        validateType(type);
        validateColor(color);
        this.type = type;
        this.color = color;
    }

    private static void validateType(FigureType type) {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null");
        }
    }

    private static void validateColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Цвет фигуры не может быть пустым");
        }
    }

    public FigureType getType() {
        return type;
    }

    public void setType(FigureType type) {
        validateType(type);
        this.type = type;
    }

    public String getName() {
        return type.getTitle();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        validateColor(color);
        this.color = color;
    }

    public abstract double calculateMainLine();

    public abstract double calculateArea();

    public String getInfo() {
        return "Фигура: " + type.getTitle() + ", цвет: " + color;
    }

    @Override
    public int compareTo(Figure other) {
        return Double.compare(this.calculateArea(), other.calculateArea());
    }

    @Override
    public String toString() {
        return "Figure{"
                + "type=" + type
                + ", color='" + color + '\''
                + '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Figure figure = (Figure) other;
        return type == figure.type && Objects.equals(color, figure.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, color);
    }
}
