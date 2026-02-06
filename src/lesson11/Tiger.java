package lesson11;

import lesson11.interfaces.Huntable;
import lesson11.interfaces.Soundable;

public class Tiger extends Animal implements Soundable, Huntable {
    public Tiger(String name, int age, String food) {
        super("Тигр", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Ем все, что двигается и не только");
    }

    @Override
    public void moveOnLegs() {
        System.out.println("Мчусь быстрее газели");
    }

    @Override
    public void sound() {
        System.out.println("Рычу громче всех");
    }

    @Override
    public void hunt() {
        System.out.println("Охочусь тихо, но быстро и беспощадно");
    }
}
