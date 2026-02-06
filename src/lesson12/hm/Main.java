package lesson12.hm;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1: Определение типов данных \n" +
                "Определение типов данных. Для каждого из приведенных ниже выражений определите, \n" +
                "к какому типу данных оно относится (примитивному или ссылочному):\n");

        System.out.println("int x = 10; - Примитивный тип данных\n" +
        "String str = Hello; - Ссылочный тип данных\n" +
        "boolean isTrue = true; - Примитивный тип данных\n" +
        "double d = 3.14; - Примитивный тип данных\n" +
        "Integer i = new Integer(20); - Ссылочный тип данных\n" +
        "ArrayList<Integer> list = new ArrayList<>(); - Ссылочный тип данных\n" +
        "char c = 'a'; - Примитивный тип данных\n" +
        "float f = 2.718f; - Примитивный тип данных\n");

        System.out.println("Задание 2: Преобразования типов \n" +
                "- Преобразуйте целое число int в строку String. \n" +
                "- Преобразуйте строку String, содержащую числовое значение, в целочисленный тип int. \n" +
                "- Преобразуйте вещественное число double в целое число int с потерей дробной части. \n" +
                "* Преобразуйте массив целых чисел int[] в список ArrayList<Integer> с использованием автоупаковки.\n");

        int number = 1584;
        String stringFromNumber = String.valueOf(number);
        System.out.println(stringFromNumber + " - Преобразовано из целого числа int в строку");
        int intFromString = Integer.parseInt(stringFromNumber);
        System.out.println(intFromString + " - Преобразовано из строки String в целое число int");
        double doubleNumber = 13.54;
        int intFromDouble = (int) doubleNumber;
        System.out.println(intFromDouble + " - Преобразовано из числа " + doubleNumber);

        System.out.println("\nЗадание 3: Работа с классами-обёртками \n" +
                "Создайте программу, которая демонстрирует работу с классами-обёртками. Программа должна выполнять следующее:\n" +
                "- Создать объект класса Integer с помощью конструктора и методом valueOf().\n" +
                "- Использовать метод equals() для сравнения двух объектов Integer.\n" +
                "- Применить метод parseInt() для преобразования строки в целое число.\n ");

        Integer objFromConstructor = new Integer(1888);
        System.out.println(objFromConstructor + " - Объект Integer objFromConstructor с помощью конструктора");

        String stringForInteger = "1889";
        Integer objFromString = Integer.valueOf(stringForInteger);
        System.out.println(objFromString + " - Объект Integer objFromString с помощью метода valueOf()");

        if (!objFromConstructor.equals(objFromString)){
            System.out.println("Объекты Integer objFromString и objFromConstructor не равны");
        } else {
            System.out.println("Объекты Integer objFromString и objFromConstructor равны");
        }

        int intFromNumberString = Integer.parseInt(stringForInteger);
        System.out.println(intFromNumberString + " - Объект Integer intFromNumberString с помощью метода parseInt");
    }
}
