package figures.model;

import figures.exception.InvalidFigureDimensionException;

import java.util.Objects;

public class Circle extends Figure {
    private double radius;

    public Circle(String color, double radius) {
        super(FigureType.CIRCLE, color);
        validateRadius(radius);
        this.radius = radius;
    }

    private static void validateRadius(double radius) {
        if (radius <= 0) {
            throw new InvalidFigureDimensionException("Радиус должен быть больше 0, передано: " + radius);
        }
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        validateRadius(radius);
        this.radius = radius;
    }

    public double calculateCircumference() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public double calculateMainLine() {
        return calculateCircumference();
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
                + ", радиус: " + radius
                + ", " + getType().getLineName() + ": " + calculateCircumference()
                + ", площадь: " + calculateArea();
    }

    @Override
    public String toString() {
        return "Circle{"
                + "name='" + getName() + '\''
                + ", color='" + getColor() + '\''
                + ", radius=" + radius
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
        Circle that = (Circle) other;
        return Double.compare(radius, that.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
