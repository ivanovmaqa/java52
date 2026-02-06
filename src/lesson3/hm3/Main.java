package lesson3.hm3;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nДЗ урока 3. Есть массив чисел от 1 до 30. Выводить в консоль все четные числа, кроме 6, 10, 14. " +
                "\nКак только цикл дойдет до 23, остановить вывод и написать в консоль “Достигнуто целевое число!”");
        long[] arrayForNumbers = new long[29];
        int except1 = 6;
        int except2 = 10;
        int except3 = 14;

        for (int index = 0; index < arrayForNumbers.length; index++) {
            arrayForNumbers[index] = index + 1;

            if (index == 22) {
                System.out.println("Достигнуто целевое число!");
                break;
            }

            if (arrayForNumbers[index] % 2 != 0){
                continue;
            }

            if (index != except1 - 1 && index != except2 - 1 && index != except3 - 1) {
                System.out.println(arrayForNumbers[index]);
            }
        }
    }
}
