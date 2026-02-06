package lesson6.hm;

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Animal(101, 32, "Рекс", "черный", 4, "мясо");
        Animal animal2 = new Animal(35, 5, "Мурзик", "белый", 4, "рыба");
        Animal animal3 = new Animal(55, 12, "Рекс", "черный", 4, "корм");

        System.out.println("1) Животные говорят о своих параметрах по отдельности:");

        animal1.sayName();
        animal1.sayHeight();
        animal1.sayWeight();
        animal1.sayColour();
        animal1.sayNumberOfPaws();
        animal1.sayFavoriteFood();
        System.out.println();

        animal2.sayName();
        animal2.sayHeight();
        animal2.sayWeight();
        animal2.sayColour();
        animal2.sayNumberOfPaws();
        animal2.sayFavoriteFood();
        System.out.println();

        animal3.sayName();
        animal3.sayHeight();
        animal3.sayWeight();
        animal3.sayColour();
        animal3.sayNumberOfPaws();
        animal3.sayFavoriteFood();

        System.out.println("\n2)Демонстрация доступности параметров животных из других классов через get:");

        System.out.println("Животное по имени " + animal2.getName() + ", имеет рост " + animal2.getHeight() + " см, " +
                "вес " + animal2.getWeight() + " кг, цвет " + animal2.getColour() + ", количество лап " +
                animal2.getNumberOfPaws() + " штуки и любимая еда " + animal2.getFavoriteFood() + ".");

        System.out.println("\n3)Меняем рост, вес и любимую еду третьего животного через метод set:");

        animal3.setHeight(101);
        animal3.setWeight(32);
        animal3.setFavoriteFood("мясо");

        animal3.sayName();
        animal3.sayHeight();
        animal3.sayWeight();
        animal3.sayColour();
        animal3.sayNumberOfPaws();
        animal3.sayFavoriteFood();

        System.out.println("\n4)Сравнение животных:");

        if (animal1.equals(animal2)) {
            System.out.println("Животные 1 и 2 одинаковые.");
        } else {
            System.out.println("Животные 1 и 2 разные.");
        }

        if (animal1.equals(animal3)) {
            System.out.println("Животные 1 и 3 одинаковые.");
        } else {
            System.out.println("Животные 1 и 3 разные.");
        }


    }
}


