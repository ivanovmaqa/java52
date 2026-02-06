package lesson11.hm;

import lesson11.hm.interfaces.Quackable;

public class RubberDuck extends Duck {
    public RubberDuck(String name, int age, String color) {
        super("Резиновая", name, age, color);
    }

    @Override
    public void swim() {
        System.out.println("Плаваю как лодочка, если подтолкнуть.");
    }

    public void whistle() {
        System.out.println("Могу свистеть, когда на меня нажмут.");
    }
}
