package lesson4.hm;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //Домашнее задание
        //1) Создать массив 6 на 6 сразу с числами (сразу с числами)
        //2) Перезаписать во все ячейки нули (0)
        //3) Вывести диагональ снизу вверх слева направо
        //4) Вывести в шахматном порядке

        int[][] zeroArray = {
                {1, 2, 3, 5, 8, 2},
                {3, 5, 6, 2, 3, 5},
                {1, 2, 3, 5, 4, 5},
                {1, 4, 5, 6, 2, 3},
                {3, 5, 6, 2, 3, 5},
                {1, 2, 3, 5, 4, 5}
        };

        for (int verticalIndex = 0; verticalIndex < zeroArray.length; verticalIndex++) {
            for (int horizontalIndex = 0; horizontalIndex < zeroArray[verticalIndex].length; horizontalIndex++) {
                zeroArray[verticalIndex][horizontalIndex] = 0;
                System.out.print(zeroArray[verticalIndex][horizontalIndex]);
            }
            System.out.println();
        }

//        или так заполнить нулями
//        for (int[] rows: zeroArray){
//            Arrays.fill(rows, 0);
//        }

        for (int verticalIndex = 0; verticalIndex < zeroArray.length; verticalIndex++) {
            int[] nestedArray = zeroArray[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                if (horizontalIndex == nestedArray.length - 1 - verticalIndex) {
                    System.out.print(nestedArray[horizontalIndex] + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }

        for (int verticalIndex = 0; verticalIndex < zeroArray.length; verticalIndex++) {
            int[] nestedArray = zeroArray[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                if (verticalIndex % 2 == 0 && horizontalIndex % 2 == 0 || verticalIndex % 2 != 0 && horizontalIndex % 2 != 0) {
                    System.out.print(nestedArray[horizontalIndex] + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
    }
}
