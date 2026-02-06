package lesson15;

import lesson14.CollectionUtils;
import lesson14.CollectionUtilsImpl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем пустой сет и наполняем его элементами");
        Set<Integer> set = new TreeSet<>();

        System.out.println("add(E e): Добавляет элемент в список на определенной позиции.");
        set.add(4);
        set.add(1);
        set.add(8);
        set.add(2);
        set.add(99);
        set.add(2);

        System.out.println(set + "\n");
//        System.out.println("size(): Возвращает количество элементов в множестве");
//        System.out.println(set.size() + "\n");
//
//        System.out.println("remove(int index): Удаляет элемент из множества, если элемент присутствует.");
//        set.remove(8);
//        set.remove(15);
//        System.out.println("size(): Возвращает количество элементов в множестве");
//        System.out.println(set.size() + "\n");
//
//        System.out.println("isEmpty(): Проверяет, пусто ли множество.");
//        System.out.println(set.isEmpty() + "\n");
//
////        for (Integer number : set) {
////            if (number == 2) {
////                set.remove(number);
////            }
////        }
//
//        Iterator<Integer> iterator = set.iterator();
//        while (iterator.hasNext()) {
//            if (iterator.next() == 2) {
//                iterator.remove();
//            }
//        }
        Set<Integer> set1 = new TreeSet<>();

        System.out.println("add(E e): Добавляет элемент в список на определенной позиции.");
        set1.add(4);
        set1.add(3);
        set1.add(12);
        set1.add(5);
        set1.add(99);

        System.out.println(set1 + "\n");

        CollectionUtils collectionUtils = new CollectionUtilsImpl();
        System.out.println("Метод intersection");
        System.out.println(collectionUtils.intersection(set1, set));

        System.out.println("Метод difference");
        System.out.println(collectionUtils.difference(set1, set));

        System.out.println("Метод unionWithoutDuplicate");
        System.out.println(collectionUtils.unionWithoutDuplicate(set, set1));

        System.out.println("Метод intersectionWithoutDuplicate");
        System.out.println(collectionUtils.intersectionWithoutDuplicate(set, set1));
    }
}
