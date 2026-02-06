package lesson5;

/**
 * Создание метод
 * <p>
 * 1 - Модификаторы доступа
 * public - публичный, доступен внутри всего проекта
 * protected - доступен только внутри пакета (папки) или наследников(?)
 * (package) - по умолчанию, доступен только внутри пакета
 * private - доступен только внутри текущего класса
 * <p>
 * 2 - static (необязательный)
 * 3 - возвращаемый тип (void - ничего не возвращает, boolean или int и так далее, указывает, что результатом выполнения
 * данного метода будет какое-то значение того или иного типа данных
 * 4 - название метода (строится в глагольной форме - calculate, print и так далее)
 * 5 - входящие параметры (передаются внутри круглых скобок (), передаются с указанием типа и названием параметра (String name, int age)
 * 6 - тело метода (тот код, который выполняется в рамках данного метода)
 */
public class MathUtils {

    /**
     * Метод расчета периметра треугольника (с выводом в консоль, не возвращая значения)
     *
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     */
    public static void calculateTrianglePerimeterAndPrint(int a, int b, int c) {
        int perimeter = a + b + c;
        System.out.println("Периметр треугольника - " + perimeter);
    }

    /**
     * Метод расчета периметра треугольника (с возвратом значения - результата выполнения метода)
     *
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     */
    public static int calculateTrianglePerimeter(int a, int b, int c) {
        int perimeter = a + b + c;
        return perimeter;
    }

    /**
     * Метод расчета периметра квадрата (с возвратом значения - результата выполнения метода)
     *
     * @param a длина любой стороны
     */
    public static int calculateSquarePerimeter(int a) {
        int perimeter = a * 4;
        return perimeter;
    }

    /**
     * Метод расчета периметра (длины окуржности) круга (с возвратом значения - результата выполнения метода)
     *
     * @param a радиус круга a
     */
    public static double calculateCirclePerimeter(double a) {
        double perimeter = 2 * Math.PI * a;
        return perimeter;
    }

    /**
     * Метод расчета периметра трапеции (с возвратом значения - результата выполнения метода)
     *
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     * @param d длина стороны d
     */
    public static int calculateTrapezoidPerimeter(int a, int b, int c, int d) {
        int perimeter = a + b + c + d;
        return perimeter;
    }

    /**
     * Метод расчета периметра (длины окружности) овала (с возвратом значения - результата выполнения метода)
     *
     * @param a длина полуоси a
     * @param b длина полуоси b
     */
    public static double calculateOvalPerimeter(double a, double b) {
        double perimeter = Math.PI * (a + b);
        return perimeter;

        //Домашнее задание
        //Реализовать по аналогии для фигур 2-5 (реализовано выше)
        //использовать методы, чтобы методы отвечали только за 1 функцию (посчитать площадь) (реализовано ниже)

    }

    /**
     * Метод расчета площади треугольника (с возвратом значения - результата выполнения метода)
     *
     * @param b длина основания a
     * @param a длина высоты h
     */
    public static double calculateTriangleArea(double a, double h) {
        double area = (a * h) / 2;
        return area;
    }

    /**
     * Метод расчета площади квадрата (с возвратом значения - результата выполнения метода)
     *
     * @param a длина любой стороны
     */
    public static int calculateSquareArea(int a) {
        int area = a * a;
        return area;
    }

    /**
     * Метод расчета площади круга (с возвратом значения - результата выполнения метода)
     *
     * @param a радиус круга
     */
    public static double calculateCircleArea(double a) {
        double area = 3.14 * a * a;
        return area;
    }

    /**
     * Метод расчета площади трапеции (с возвратом значения - результата выполнения метода)
     *
     * @param a длина основания a
     * @param b длина основания b
     * @param h длина высоты h (перпендикуляр между основаниями)
     */
    public static double calculateTrapezoidArea(double a, double b, double h) {
        double area = h * (a + b) / 2;
        return area;
    }

    /**
     * Метод расчета площади овала (с возвратом значения - результата выполнения метода)
     *
     * @param a длина полуоси a
     * @param b длина полуоси b
     */
    public static double calculateOvalArea(double a, double b) {
        double area = 3.14 * a * b;
        return area;
    }

}
