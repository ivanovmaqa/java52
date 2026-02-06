package lesson16;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class Coin implements Comparable<Coin>{
    private int nominal;
    private int year;
    private String metalName;
    private double diameter;

    public Coin(int nominal, int year, String metalName, double diameter) {
        this.nominal = nominal;
        this.year = year;
        this.metalName = metalName;
        this.diameter = diameter;
    }

    public int getNominal() {
        return nominal;
    }

    public int getYear() {
        return year;
    }

    public String getMetalName() {
        return metalName;
    }

    public double getDiameter() {
        return diameter;
    }

    public void setNominal(int nominal) {
        this.nominal = nominal;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMetalName(String metalName) {
        this.metalName = metalName;
    }

    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coin coin = (Coin) o;
        return getNominal() == coin.getNominal() && getYear() == coin.getYear() && Double.compare(getDiameter(), coin.getDiameter()) == 0 && Objects.equals(getMetalName(), coin.getMetalName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNominal(), getYear(), getMetalName(), getDiameter());
    }

    @Override
    public String toString() {
        return "Coin{" +
                "nominal=" + nominal +
                ", year=" + year +
                ", metalName='" + metalName + '\'' +
                ", diameter=" + diameter +
                '}';
    }

    @Override
    public int compareTo(@NotNull Coin o) {
        //Сначала сортируем по номиналу по убыванию
        if (this.nominal != o.nominal) {
            return o.nominal - this.nominal;
        }
        //Потом сортируем по году по возрастанию
        if (this.year != o.year) {
            return this.year - o.year;
        }
        //Потом сортируем по металу по возрастанию (от А до Я)
        if (!this.metalName.equals(o.metalName)){
            return this.metalName.compareTo(o.metalName);
        }
        //Потом сортируем по диаметру по убыванию
        if (this.diameter != o.diameter) {
            return Double.compare(o.diameter, this.diameter);
        }
        return 0;
    }
}
