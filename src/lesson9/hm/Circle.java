package lesson9.hm;

import java.util.Objects;

public class Circle extends Shape {
    private double radiusOfCircle;

    public Circle(double radiusOfCircle) {
        this.radiusOfCircle = radiusOfCircle;
    }

    @Override
    public double area() {
        return Math.PI * radiusOfCircle * radiusOfCircle;
    }

    public double getRadiusOfCircle() {
        return radiusOfCircle;
    }

    public void setRadiusOfCircle(double radiusOfCircle) {
        this.radiusOfCircle = radiusOfCircle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(radiusOfCircle, circle.radiusOfCircle) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radiusOfCircle);
    }

    @Override
    public String toString() {
        return String.format("Площадь круга: %.2f", area());
    }
}
