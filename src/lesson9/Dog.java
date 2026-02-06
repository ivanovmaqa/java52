package lesson9;

public class Dog extends Animal{

    public Dog(String name, int age, double weight) {
        super("Собака", name, age, weight);
    }

    public void beTheGoodBoy() {
        System.out.println("Виляю хвостом и облизываю хозяина.");
    }
    public void runForTheBall() {
        System.out.println("Мчусь за мячом дома и на улице.");
    }

    @Override
    public void move() {
        System.out.println("Скачу во все четыре лапы.");
    }

    @Override
    public void eat() {
        System.out.println("Ем всё, всегда и везде.");
    }
}
