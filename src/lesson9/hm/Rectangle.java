package lesson9.hm;

import java.util.Objects;

public class Rectangle extends Shape {
    private double sideAOfRectangle;
    private double sideBOfRectangle;

    public Rectangle(double sideAOfRectangle, double sideBOfRectangle) {
        this.sideAOfRectangle = sideAOfRectangle;
        this.sideBOfRectangle = sideBOfRectangle;
    }

    @Override
    public double area() {
        return sideAOfRectangle * sideBOfRectangle;
    }

    public double getSideAOfRectangle() {
        return sideAOfRectangle;
    }

    public double getSideBOfRectangle() {
        return sideBOfRectangle;
    }

    public void setSideAOfRectangle(double sideAOfRectangle) {
        this.sideAOfRectangle = sideAOfRectangle;
    }

    public void setSideBOfRectangle(double sideBOfRectangle) {
        this.sideBOfRectangle = sideBOfRectangle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rectangle rectangle = (Rectangle) o;
        return Double.compare(sideAOfRectangle, rectangle.sideAOfRectangle) == 0 && Double.compare(sideBOfRectangle, rectangle.sideBOfRectangle) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(sideAOfRectangle, sideBOfRectangle);
    }

    @Override
    public String toString() {
        return String.format("Площадь прямоугольника: %.2f", area());
    }
}
