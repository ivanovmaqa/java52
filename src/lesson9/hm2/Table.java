package lesson9.hm2;

public class Table extends Furniture {
    public Table(double weight, int numberOfLegs) {
        super("Стол", "твердый", weight, numberOfLegs);
    }

    @Override
    public void whatToUseFor() {
        System.out.println("Удобно работать и обедать.");
    }

    @Override
    public void whereToUse() {
        System.out.println("Можно использовать в гостиной, в комнате и в офисе.");
    }

    public void sizeOfTable() {
        System.out.println("Бываю письменным, обеденным, большим и маленьким, и даже журнальным, а можно и все сразу.");
    }
}
