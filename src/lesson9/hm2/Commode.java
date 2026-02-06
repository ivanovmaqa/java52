package lesson9.hm2;

public class Commode extends Furniture {
    public Commode(double weight, int numberOfLegs) {
        super("Комод", "твердый", weight, numberOfLegs);
    }

    @Override
    public void whatToUseFor() {
        System.out.println("Хранить вещи и безделушки.");
    }

    @Override
    public void whereToUse() {
        System.out.println("Можно использовать в комнате, спальне и даже на кухне.");
    }

    public void numberOfBoxes() {
        System.out.println("Ящиков столько, что хватит всем в семье.");
    }
}
