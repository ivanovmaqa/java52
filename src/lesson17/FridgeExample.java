package lesson17;

import java.util.Map;

public class FridgeExample {
    public static void main(String[] args) {
        Fridge fridge = new Fridge();
        fridge.addProduct("Банан", 200);
        fridge.addProduct("Масло", 500);
        fridge.addProduct("Банан", 400);
        fridge.addProduct("Йогурт", 150);
        fridge.addProduct("Колбаса", 1000);

        System.out.println("\nБерем продукт из холодильника (вывод в консоль сделан для проверки)");
        fridge.takeProduct("Банан", 300);

        System.out.println("\nВыводим вес всех продуктов");
        fridge.printWeightAllProducts();

        System.out.println("\nВыводим вес конкретного");
        fridge.printWeightProduct("Банан");

        System.out.println("\nВыводим наименование продукта, который закончится первый");
        fridge.printLeastWeightProduct();

        System.out.println("\nВыводим наименование продукта, которого больше всего");
        fridge.printMostWeightProduct();

        System.out.println("\nВывести все продукты (название + вес) по алфавиту от Я до А");
        fridge.printAllProductsFromZToA();

        System.out.println("\nВывести все продукты (название + вес) по весу от большего к меньшему");
        fridge.printAllProductsWeightDesc();
    }
}
