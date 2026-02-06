package lesson9;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat ("Мурзик", 15, 10);
        cat.eat();
        cat.move();
        cat.lookAtOwnerWithContempt();
        System.out.println(cat + "\n");

        Dog dog = new Dog("Дружок", 3, 15);
        dog.eat();
        dog.move();
        dog.runForTheBall();
        dog.beTheGoodBoy();
        System.out.println(dog + "\n");

        Bird bird = new Bird("Наташа", 100, 50);
        bird.eat();
        bird.fly();
        bird.move();
        System.out.println(bird + "\n");

        Animal bird2 = new Bird("Глаша", 20, 2);
        bird2.eat();
        bird2.move();
        System.out.println(bird2 + "\n");

//        System.out.println("Работаем с животными пакетно");
//        Animal[] animals = {cat, bird, dog, bird2};
//        for (Animal animal : animals){
//            System.out.println(animal);
//            animal.eat();
//            animal.move();
//            System.out.println();
//            //чтобы поработать с индивидуальными методами животных:
//            if (animal instanceof Cat) {
//                //абстракцию снимаю, распаковываю
//                Cat catFromArray = (Cat) animal;
//                catFromArray.lookAtOwnerWithContempt();
//            }
//
//            if (animal instanceof Dog) {
//                //абстракцию снимаю, распаковываю
//                Dog dogFromArray = (Dog) animal;
//                dogFromArray.runForTheBall();
//                dogFromArray.beTheGoodBoy();
//            }
//
//            if (animal instanceof Bird) {
//                //абстракцию снимаю, распаковываю
//                Bird birdFromArray = (Bird) animal;
//                birdFromArray.fly();
//            }
//        }
    }
}
