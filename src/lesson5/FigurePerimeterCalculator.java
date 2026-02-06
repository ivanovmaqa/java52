package lesson5;

import java.util.Scanner;

public class FigurePerimeterCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор периметров");

        boolean isNeedContinue = true;
        while (isNeedContinue) {
            System.out.println("Выберите фигуру, по которой вы хотите посчитать периметр: ");
            System.out.println("1 - треугольник");
            System.out.println("2 - квадрат");
            System.out.println("3 - круг");
            System.out.println("4 - трапеция");
            System.out.println("5 - овал");
            System.out.println("0 - выход");


            //класс, который имеет функционал работы с консолью на чтении и запись
            //Есть 2 режима, режим указывается при создании
            // - IN - читаем из консоли
            // - OUT - пишем в консоль

            Scanner scanner = new Scanner(System.in);
            int userChoice = scanner.nextInt();

            if (userChoice == 1) {
                System.out.println("Введите сторону a:");
                int a = scanner.nextInt();
                System.out.println("Введите сторону b:");
                int b = scanner.nextInt();
                System.out.println("Введите сторону c:");
                int c = scanner.nextInt();
                System.out.println("Периметр треугольника: " + MathUtils.calculateTrianglePerimeter(a, b, c));
            } else if (userChoice == 2) {
                System.out.println("Введите сторону квадрата a:");
                int a = scanner.nextInt();
                System.out.println("Периметр квадрата: " + MathUtils.calculateSquarePerimeter(a));
            } else if (userChoice == 3) {
                System.out.println("Введите радиус круга a:");
                int a = scanner.nextInt();
                System.out.println("Периметр/длина окружности круга: %2f\n" + MathUtils.calculateCirclePerimeter(a));
            } else if (userChoice == 4) {
                System.out.println("Введите сторону трапеции a:");
                int a = scanner.nextInt();
                System.out.println("Введите сторону трапеции b:");
                int b = scanner.nextInt();
                System.out.println("Введите сторону трапеции c:");
                int c = scanner.nextInt();
                System.out.println("Введите сторону трапеции d:");
                int d = scanner.nextInt();
                System.out.println("Периметр трапеции: " + MathUtils.calculateTrapezoidPerimeter(a, b, c, d));
            } else if (userChoice == 5) {
                System.out.println("Введите полуось a:");
                int a = scanner.nextInt();
                System.out.println("Введите полуось b:");
                int b = scanner.nextInt();
                System.out.println("Периметр овала: %2f\n" + MathUtils.calculateOvalPerimeter(a, b));
            } else if (userChoice == 0) {
                isNeedContinue = false;
            } else {
                System.out.println("Такого пункта меню пока нет! Выберите фигуру из списка");
            }
        }
        System.out.println("Спасибо, что воспользовались программой. Возвращайтесь!");
    }
}
