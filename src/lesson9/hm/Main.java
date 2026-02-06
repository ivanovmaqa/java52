package lesson9.hm;

public class Main {
    public static void main(String[] args) {
        System.out.println("1) Фигуры с методами по порядку:" + "\n");
        Circle circle = new Circle(15.1);
        circle.area();
        System.out.println(circle + "\n");

        Rectangle rectangle = new Rectangle(10, 20);
        rectangle.area();
        System.out.println(rectangle + "\n");

        Triangle triangle = new Triangle(10, 20);
        triangle.area();
        System.out.println(triangle + "\n");

        System.out.println("2) Полиморфизм и абстракция:" + "\n");
        Shape triangle2 = new Triangle(8, 4);
        triangle2.area();
        System.out.println(triangle2 + "\n");

        System.out.println("3) Работаем с фигурами пакетно:");
        Shape[] shapes = {circle, rectangle, triangle, triangle2};
        for (Shape shape : shapes) {
            System.out.println();
            System.out.println(shape);
            shape.area();
        }
    }
}
