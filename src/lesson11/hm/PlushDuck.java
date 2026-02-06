package lesson11.hm;

import lesson11.hm.interfaces.Quackable;

public class PlushDuck extends Duck implements Quackable {
    public PlushDuck(String name, int age, String color) {
        super("Плюшевая", name, age, color);
    }

    @Override
    public void swim() {
        System.out.println("Могу плавать, если меня включить.");
    }

    @Override
    public void quack() {
        System.out.println("Люблю крякать почти как настоящая, когда плыву.");
    }
}
