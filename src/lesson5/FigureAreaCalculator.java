package lesson5;

import java.util.Scanner;

public class FigureAreaCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор площади");

        boolean isNeedContinue = true;
        while (isNeedContinue) {
            System.out.println("Выберите фигуру, по которой вы хотите посчитать площадь: ");
            System.out.println("1 - треугольник");
            System.out.println("2 - квадрат");
            System.out.println("3 - круг");
            System.out.println("4 - трапеция");
            System.out.println("5 - овал");
            System.out.println("0 - выход");


            //Домашнее задание
            //использовать методы, чтобы методы отвечали только за 1 функцию (посчитать площадь)

            Scanner scanner = new Scanner(System.in);
            int userChoice = scanner.nextInt();

            if (userChoice == 1) {
                System.out.println("Введите основание a:");
                double a = scanner.nextInt();
                System.out.println("Введите высоту h:");
                double h = scanner.nextInt();
                System.out.println("Площадь треугольника: " + MathUtils.calculateTriangleArea(a, h));
            } else if (userChoice == 2) {
                System.out.println("Введите сторону квадрата a:");
                int a = scanner.nextInt();
                System.out.println("Площадь квадрата: " + MathUtils.calculateSquareArea(a));
            } else if (userChoice == 3) {
                System.out.println("Введите радиус круга a:");
                double a = scanner.nextInt();
                System.out.println("Площадь круга: " + MathUtils.calculateCircleArea(a));
            } else if (userChoice == 4) {
                System.out.println("Введите основание a:");
                double a = scanner.nextInt();
                System.out.println("Введите основание b:");
                double b = scanner.nextInt();
                System.out.println("Введите высоту h:");
                double h = scanner.nextInt();
                System.out.println("Площадь трапеции: " + MathUtils.calculateTrapezoidArea(a, b, h));
            } else if (userChoice == 5) {
                System.out.println("Введите полуось a:");
                double a = scanner.nextInt();
                System.out.println("Введите полуось b:");
                double b = scanner.nextInt();
                System.out.println("Площадь овала: " + MathUtils.calculateOvalArea(a, b));
            } else if (userChoice == 0) {
                isNeedContinue = false;
            } else {
                System.out.println("Такого пункта меню пока нет! Выберите фигуру из списка");
            }
        }
        System.out.println("Спасибо, что воспользовались программой. Возвращайтесь!");
    }
}
