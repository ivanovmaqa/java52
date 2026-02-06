package lesson9.hm2;

import java.util.Objects;

public class Furniture {
    private final String type;
    private final String hardness;
    private double weight;
    private int numberOfLegs;

    public Furniture(String type, String hardness, double weight, int numberOfLegs) {
        this.type = type;
        this.hardness = hardness;
        this.weight = weight;
        this.numberOfLegs = numberOfLegs;
    }

    public void whatToUseFor() {
        System.out.println("Сидеть, писать, обедать, хранить, лежать!");
    }

    public void whereToUse() {
        System.out.println("В гостинной, в ванной, дома и на улице...");
    }

    public String getType() {
        return type;
    }

    public String getHardness() {
        return hardness;
    }

    public double getWeight() {
        return weight;
    }

    public int getNumberOfLegs() {
        return numberOfLegs;
    }


    public void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Furniture furniture = (Furniture) o;
        return numberOfLegs == furniture.numberOfLegs && Double.compare(weight, furniture.weight) == 0 && Objects.equals(type, furniture.type) && Objects.equals(hardness, furniture.hardness);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, numberOfLegs, weight, hardness);
    }

    @Override
    public String toString() {
        return String.format("Это %s, очень %s, вес %s кг и стоит на %d ножках.", type, hardness, weight,
                numberOfLegs);
    }
}
