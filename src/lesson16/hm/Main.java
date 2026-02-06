package lesson16.hm;

import lesson16.Coin;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Coin coin1 = new Coin(5, 1999, "Золото", 2.5);
        Coin coin2 = new Coin(5, 1990, "Gold", 2.5);
        Coin coin3 = new Coin(10, 1990, "Gold", 2.5);
        Coin coin4 = new Coin(50, 1899, "Олово", 5);
        Coin coin5 = new Coin(5, 1869, "Silver", 10);
        Coin coin6 = new Coin(5, 1869, "Paladium", 10);
        Coin coin7 = new Coin(7, 1869, "Палладий", 15);
        Coin coin8 = new Coin(7, 1833, "Палладий", 10);

        System.out.println("Вариант 1 - используем внешний сорртировщик");
        Set<Coin> coins = new TreeSet<>(new SortByDiameterComparator());
        coins.add(coin1);
        coins.add(coin2);
        coins.add(coin3);
        coins.add(coin4);
        coins.add(coin5);
        coins.add(coin6);
        coins.add(coin7);
        coins.add(coin8);

        for (Coin coin : coins) {
            System.out.println(coin);
        }

        System.out.println("Вариант 2 - используем анонимный класс");
        Set<Coin> coins2 = new TreeSet<>(new Comparator<Coin>() {
            @Override
            public int compare(Coin o1, Coin o2) {
                //сортируем по металлу по алфавиту (от Я до А, от Z до A)
                if (!o1.getMetalName().equals(o2.getMetalName())) {
                    return o2.getMetalName().compareTo(o1.getMetalName());
                }

                //сортируем по номиналу от большего к меньшему
                if (o1.getNominal() != o2.getNominal()) {
                    return o2.getNominal() - o1.getNominal();
                }

                //затем сортируем по диаметру от меньшего к большему
                return Double.compare(o1.getDiameter(), o2.getDiameter());
            }
        });
        coins2.addAll(coins);

        for (Coin coin : coins2) {
            System.out.println(coin);
        }
    }
}
