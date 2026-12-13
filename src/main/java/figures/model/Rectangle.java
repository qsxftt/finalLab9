package figures.model;

import figures.exception.InvalidFigureDimensionException;

import java.util.Objects;

public class Rectangle extends Figure {
    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(FigureType.RECTANGLE, color);
        validateSide("Ширина", width);
        validateSide("Высота", height);
        this.width = width;
        this.height = height;
    }

    private static void validateSide(String name, double value) {
        if (value <= 0) {
            throw new InvalidFigureDimensionException(name + " должна быть больше 0, передано: " + value);
        }
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        validateSide("Ширина", width);
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        validateSide("Высота", height);
        this.height = height;
    }

    public double calculateDiagonal() {
        return Math.sqrt(width * width + height * height);
    }

    @Override
    public double calculateMainLine() {
        return calculateDiagonal();
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
                + ", стороны: " + width + " и " + height
                + ", " + getType().getLineName() + ": " + calculateDiagonal()
                + ", площадь: " + calculateArea();
    }

    @Override
    public String toString() {
        return "Rectangle{"
                + "name='" + getName() + '\''
                + ", color='" + getColor() + '\''
                + ", width=" + width
                + ", height=" + height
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
        if (!super.equals(other)) {
            return false;
        }
        Rectangle that = (Rectangle) other;
        return Double.compare(width, that.width) == 0 && Double.compare(height, that.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }
}
