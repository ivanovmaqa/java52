package lesson9.hm2;

public class Main {
    public static void main(String[] args) {
        System.out.println("1) Демонстрируем мебель по порядку с общими и индивидуальными методами:" + "\n");
        Armchair armchair = new Armchair(15.5, 4);
        armchair.whatToUseFor();
        armchair.whereToUse();
        armchair.whoLoveToUse();
        System.out.println(armchair + "\n");

        Table table = new Table(10, 4);
        table.whatToUseFor();
        table.whereToUse();
        table.sizeOfTable();
        System.out.println(table + "\n");

        Commode commode = new Commode(20, 6);
        commode.whatToUseFor();
        commode.whereToUse();
        commode.numberOfBoxes();
        System.out.println(commode + "\n");

        System.out.println("2) Полиморфизм и абстракция:" + "\n");
        Furniture table2 = new Table(4, 3);
        table2.whatToUseFor();
        table2.whereToUse();
        System.out.println(table2 + "\n");

        System.out.println("3) Работаем с мебелью пакетно (со снятием абстрации, распаковкой):");
        Furniture[] furnitures = {armchair, table, commode, table2};
        for (Furniture furniture : furnitures) {
            System.out.println();
            System.out.println(furniture);
            furniture.whereToUse();
            furniture.whatToUseFor();

            if (furniture instanceof Armchair) {
                //абстракцию снимаю, распаковываю
                Armchair armchairFromArray = (Armchair) furniture;
                armchairFromArray.whoLoveToUse();
            }

            if (furniture instanceof Table) {
                //абстракцию снимаю, распаковываю
                Table tableFromArray = (Table) furniture;
                tableFromArray.sizeOfTable();
            }

            if (furniture instanceof Commode) {
                //абстракцию снимаю, распаковываю
                Commode commodeFromArray = (Commode) furniture;
                commodeFromArray.numberOfBoxes();
            }
        }
    }
}
