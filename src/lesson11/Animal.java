package lesson11;

import java.util.Objects;

public abstract class Animal {
    private final String type;
    private  String name;
    private  int age;
    private String food;

    public Animal(String type, String name, int age, String food) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.food = food;
    }

    public abstract void eat();
    public abstract void moveOnLegs();

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getFood() {
        return food;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setFood(String food) {
        this.food = food;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return getAge() == animal.getAge() && Objects.equals(getType(), animal.getType()) && Objects.equals(getName(), animal.getName()) && Objects.equals(getFood(), animal.getFood());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getType(), getName(), getAge(), getFood());
    }

    @Override
    public String toString() {
        return String.format("Животное - %s, имя - %s, возраст - %s, ест - %s", type, name, age, food);
    }
}
