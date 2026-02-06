package lesson11.hm;

import lesson11.hm.interfaces.Flyable;
import lesson11.hm.interfaces.Quackable;

public class LiveDuck extends Duck implements Quackable, Flyable {
    public LiveDuck(String name, int age, String color) {
        super("Живая", name, age, color);
    }

    @Override
    public void swim() {
        System.out.println("Хочу - плыву, хочу - ныряю.");
    }

    @Override
    public void quack() {
        System.out.println("Крякаю при любой возможности.");
    }

    @Override
    public void fly() {
        System.out.println("Летаю и представляю себя белым лебедем.");
    }

    public void reproduce() {
        System.out.println("Могу создать семью и несколько утят.");
    }
}
