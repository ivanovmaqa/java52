package lesson11;

import lesson11.interfaces.Soundable;

public class Elephant extends Animal implements Soundable {
    public Elephant(String name, int age, String food) {
        super("Слон", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Ем длиным хоботом до чего дотянусь");
    }

    @Override
    public void moveOnLegs() {
        System.out.println("");
    }

    @Override
    public void sound() {
        System.out.println("");
    }
}
