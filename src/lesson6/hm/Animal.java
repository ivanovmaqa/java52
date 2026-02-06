package lesson6.hm;

import java.util.Objects;

public class Animal {
    private int height;
    private int weight;
    private final String name;
    private final String colour;
    private final int numberOfPaws;
    private String favoriteFood;

    public Animal(int height, int weight, String name, String colour, int numberOfPaws, String favoriteFood) {
        this.height = height;
        this.weight = weight;
        this.name = name;
        this.colour = colour;
        this.numberOfPaws = numberOfPaws;
        this.favoriteFood = favoriteFood;
    }

    public void sayHeight() {
        System.out.println("Мой рост " + height + " см.");
    }

    public void sayWeight() {
        System.out.println("Мой вес " + weight + " кг.");
    }

    public void sayName() {
        System.out.println("Меня зовут " + name + ".");
    }

    public void sayColour() {
        System.out.println("Мой цвет " + colour + ".");
    }

    public void sayNumberOfPaws() {
        System.out.println("У меня " + numberOfPaws + " лапы.");
    }

    public void sayFavoriteFood() {
        System.out.println("Моя любимая еда " + favoriteFood + ".");
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }

    public String getColour() {
        return colour;
    }

    public int getNumberOfPaws() {
        return numberOfPaws;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return height == animal.height && weight == animal.weight && numberOfPaws == animal.numberOfPaws && Objects.equals(name, animal.name) && Objects.equals(colour, animal.colour) && Objects.equals(favoriteFood, animal.favoriteFood);
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, weight, name, colour, numberOfPaws, favoriteFood);
    }
}
