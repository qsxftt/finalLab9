package figures.model;

import figures.exception.InvalidFigureDimensionException;

import java.util.Objects;

public class RightTriangle extends Figure {
    private double a;
    private double b;

    public RightTriangle(String color, double a, double b) {
        super(FigureType.TRIANGLE, color);
        validateSide("Первый катет", a);
        validateSide("Второй катет", b);
        this.a = a;
        this.b = b;
    }

    private static void validateSide(String name, double value) {
        if (value <= 0) {
            throw new InvalidFigureDimensionException(name + " должен быть больше 0, передано: " + value);
        }
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        validateSide("Катет", a);
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        validateSide("Катет", b);
        this.b = b;
    }

    public double calculateHypotenuse() {
        return Math.sqrt(a * a + b * b);
    }

    @Override
    public double calculateMainLine() {
        return calculateHypotenuse();
    }

    @Override
    public double calculateArea() {
        return (a * b) / 2.0;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
                + ", катеты: " + a + " и " + b
                + ", " + getType().getLineName() + ": " + calculateHypotenuse()
                + ", площадь: " + calculateArea();
    }

    @Override
    public String toString() {
        return "RightTriangle{"
                + "name='" + getName() + '\''
                + ", color='" + getColor() + '\''
                + ", a=" + a
                + ", b=" + b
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
        RightTriangle that = (RightTriangle) other;
        return Double.compare(a, that.a) == 0 && Double.compare(b, that.b) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b);
    }
}
