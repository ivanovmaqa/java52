package lesson11.hm;

import lesson11.hm.interfaces.Flyable;
import lesson11.hm.interfaces.Quackable;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        LiveDuck liveDuck = new LiveDuck("Глаша", 3, "рыжая");
        PlushDuck plushDuck = new PlushDuck("Валя", 2, "коричневая");
        RubberDuck rubberDuck = new RubberDuck("Соня", 1, "желтая");

        System.out.println("Полиморфизм и абстракция:");
        Duck plushDuck2 = new PlushDuck("Аня", 1, "белая");
        plushDuck2.swim();
        System.out.println(plushDuck2 + "\n");

        System.out.println("Работаем с утками пакетно:");
        ArrayList<Duck> ducks = new ArrayList<>();
        ducks.add(liveDuck);
        ducks.add(plushDuck);
        ducks.add(rubberDuck);
        ducks.add(plushDuck2);

        for (Duck duck : ducks) {
            System.out.println();
            System.out.println(duck);
            duck.swim();

            if (duck instanceof Flyable) {
                Flyable flyable = (Flyable) duck;
                flyable.fly();
            }

            if (duck instanceof Quackable) {
                Quackable quackable = (Quackable) duck;
                quackable.quack();
            }

            if (duck instanceof LiveDuck) {
                liveDuck = (LiveDuck) duck;
                liveDuck.reproduce();
            }

            if (duck instanceof RubberDuck) {
                rubberDuck = (RubberDuck) duck;
                rubberDuck.whistle();
            }
        }
    }
}
