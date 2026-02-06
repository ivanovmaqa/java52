package lesson11.hm;

import java.util.Objects;

public abstract class Duck {
    private final String type;
    private String name;
    private int age;
    private String color;

    public Duck(String type, String name, int age, String color) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.color = color;
    }

    public abstract void swim();

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getColor() {
        return color;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Duck duck = (Duck) o;
        return getAge() == duck.getAge() && Objects.equals(getType(), duck.getType()) && Objects.equals(getName(), duck.getName()) && Objects.equals(getColor(), duck.getColor());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getType(), getName(), getAge(), getColor());
    }

    @Override
    public String toString() {
        return String.format("Утка - %s, имя - %s, возраст - %s, цвет - %s.", type, name, age, color);
    }
}
