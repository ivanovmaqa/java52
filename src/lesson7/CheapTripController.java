package lesson7;

import java.util.Scanner;

public class CheapTripController {
    private CheapTripDB db = new CheapTripDB();

    public void start() {
        System.out.println("Добрый день! Я ваш персональный гид.");
        System.out.println("Выберите фильтр, по которому вы хотите искать туры.");
        System.out.println("1 - поиск туров по стране.");
        System.out.println("2 - поиск туров по городу.");
        System.out.println("3 - поиск туров по цене.");
        System.out.println("4 - поиск по цене и количеству звезд.");
        System.out.println("5 - просмотр всех туров.");

        Scanner scanner = new Scanner(System.in);
        int userChoice = scanner.nextInt();
        scanner.nextLine();

        if (userChoice == 1) {
            System.out.println("Введите страну, куда хотите поехать!");
            String country = scanner.nextLine();
            db.searchByCountry(country);
        } else if (userChoice == 2) {
            System.out.println("Введите город, куда хотите поехать!");
            String city = scanner.nextLine();
            db.searchByCity(city);
        } else if (userChoice == 3) {
            System.out.println("Введите цену, по которой хотите поехать от и до!");
            int fromPrice = scanner.nextInt();
            int toPrice = scanner.nextInt();
            db.searchByPrice(fromPrice, toPrice);
        } else if (userChoice == 4) {
            System.out.println("Введите цену от и до!");
            int fromPrice = scanner.nextInt();
            int toPrice = scanner.nextInt();
            System.out.println("Введите количество звезд от и до! Или введите два раза одну и ту же звезду!");
            int fromStars = scanner.nextInt();
            int toStars = scanner.nextInt();
            db.searchByPriceAndStars(fromPrice, toPrice, fromStars, toStars);
        } else if (userChoice == 5) {
            db.showAllTours();
        } else {
            System.out.println("Такого значения нет. Попробуйте еще раз!");
        }
    }
}
