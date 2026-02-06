package lesson2.hm2;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nДЗ урока 2.  Вы хотите разместить вклад в банке на сумму 1 миллион 200 тысяч рублей\n" +
                "Срок вклада 1 год\n" +
                "Вам предложено 2 варианта\n" +
                "Вариант 1 - с ежемесячной капитализацией по ставке 22%\n" +
                "Вариант 2 - с начислением процентов в конце срока по ставке 22,5%\n" +
                "1) Определить, какая сумма у вас накопится к концу сроку вклада по обоим вариантам\n" +
                "2) Выбрать наиболее выгодный\n" +
                "3) Вывести результаты в консоль");

        double money = 1_200_000;
        double percentPerYear1 = 22;
        double moneyAccumulated1 = money;

        for (int month = 1; month < 13; month++) {
            moneyAccumulated1 = moneyAccumulated1 + moneyAccumulated1 * percentPerYear1 / (100 * 12);
        }
        System.out.printf("\nНакопится к концу года по варианту 1: %.2f", moneyAccumulated1);

        double percentPerYear2 = 22.5;
        double moneyAccumulated2 = money;
        moneyAccumulated2 = moneyAccumulated2 + moneyAccumulated2 * percentPerYear2 / 100;
        System.out.printf("\nНакопится к концу года по варианту 2: %.2f", moneyAccumulated2);

        if (moneyAccumulated1 > moneyAccumulated2) {
            System.out.printf("\nНаиболее выгодный вариант 1: %.2f", moneyAccumulated1);
        } else if (moneyAccumulated1 < moneyAccumulated2) {
            System.out.printf("\nНаиболее выгодный вариант 2: %.2f", moneyAccumulated2);
        } else {
            System.out.printf("\nОба варианта равны: %.2f", moneyAccumulated1);
        }
    }
}
