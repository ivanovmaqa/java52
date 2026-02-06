package lesson2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Есть ширина и длина стола, есть ширина и длина комнаты. Вывести на консоль, сколько таких " +
                "столов влезет в комнату?");
        double widthOfTable = 154.4;
        double lengthOfTable = 200.86;
        double widthOfRoom = 2004.54;
        double lengthOfRoom = 3154.54;

        double areaOfTable = widthOfTable * lengthOfTable;
        double areaOfRoom = widthOfRoom * lengthOfRoom;

        int quantityOfTable = (int) (areaOfRoom / areaOfTable);
        System.out.println("В комнату влезет: " + quantityOfTable + " стола.");

        System.out.println("Задача 2. Есть 3 стороны треугольника, нужно вывести разносторонний, равносторонний или " +
                "равнобедренный треугольгник.");
        int a = 11;
        int b = 11;
        int c = 11;

//        /n - перенос строки

//        if (a == b && b == c && c == a) {
//            System.out.println("Треугольник равносторонний");
//        }
//        if (a==b || b == c || c == a){
//            System.out.println("Треугольник равнобедренный");
//        }
//            System.out.println("Треугольник разносторонний");


        if (a == b && b == c && c == a) {
            System.out.println("Треугольник равносторонний");
        } else if (a==b || b == c || c == a){
            System.out.println("Треугольник равнобедренный");
        } else {
            System.out.println("Треугольник разносторонний");
        }

        System.out.println("Задача 3. Необходимо вывести на консоль фразу \"Привет мир\" 10 раз.");
        System.out.println("Привет мир!");


//        for (int index = 0; index<10; index = index + 1) {
//            System.out.println("Привет мир!");
//        }

        System.out.println("\nНапечатать на консоли все четные числа от 30 до 50 включительно");

//        for (int index = 30; index < 51; index = index + 2) {
//            System.out.println(index);
//        }


//        for (int index = 30; index < 51; index = index + 1) {
//            if (index % 2 == 0) {
//                System.out.println(index);
//            }
//        }

        System.out.println("\nЗадача 5. Сколько денег мы вынесем из банка, если у нас уже есть 10 млн и мы будем " +
         "печатать деньги еще 15 дней, таким образом, что сумма будет увеличиваться на 13% ежедневно");

        double cash = 10_000_000;
        int percentPerDay = 13;

        for ( int day = 1; day < 16; day++) {
            cash = cash + cash * percentPerDay/100;
            System.out.printf("\nПромежуточная сумма: %.2f", cash);
        }
        System.out.printf ("\nИтоговая сумма: %.2f", cash);

        double money = 1_200_000;

        System.out.println("\nВариант 1.  - с ежемесячной капитализацией по ставке 22%");
        String string = "Java string";
        char[] chars = string.toCharArray();
        int arraySize = chars.length;
        System.out.println(arraySize);

        boolean i = true;
        boolean j = !i;
        i = !j;
        boolean k = !i || !j;
        boolean o = i && k;
        if (o) {
            i = !j;
        }
        System.out.println(i + "" + j + "" + k);

        int ht = 21;
        double y = 3.0;
        System.out.println(ht/y);





    }
}
