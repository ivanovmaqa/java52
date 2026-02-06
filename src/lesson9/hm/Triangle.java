package lesson9.hm;

import java.util.Objects;

public class Triangle extends Shape {
    private double altitudeOfTriangle;
    private double baseOfTriangle;

    public Triangle(double altitudeOfTriangle, double baseOfTriangle) {
        this.altitudeOfTriangle = altitudeOfTriangle;
        this.baseOfTriangle = baseOfTriangle;
    }

    @Override
    public double area() {
        return (altitudeOfTriangle * baseOfTriangle)/2;
    }

    public double getAltitudeOfTriangle() {
        return altitudeOfTriangle;
    }

    public double getBaseOfTriangle() {
        return baseOfTriangle;
    }

    public void setAltitudeOfTriangle(double altitudeOfTriangle) {
        this.altitudeOfTriangle = altitudeOfTriangle;
    }

    public void setBaseOfTriangle(double baseOfTriangle) {
        this.baseOfTriangle = baseOfTriangle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Triangle triangle = (Triangle) o;
        return Double.compare(altitudeOfTriangle, triangle.altitudeOfTriangle) == 0 && Double.compare(baseOfTriangle, triangle.baseOfTriangle) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(altitudeOfTriangle, baseOfTriangle);
    }

    @Override
    public String toString() {
        return String.format("Площадь треугольника: %.2f", area());
    }
}
