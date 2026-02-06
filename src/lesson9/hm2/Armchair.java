package lesson9.hm2;

public class Armchair extends Furniture{
    public Armchair(double weight, int numberOfLegs) {
        super("Кресло", "мягкое", weight, numberOfLegs);
    }

    @Override
    public void whatToUseFor() {
        System.out.println("Очень удобно сидеть и смотреть фильм.");
    }

    @Override
    public void whereToUse() {
        System.out.println("Можно использовать в гостиной и в комнате.");
    }

    public void whoLoveToUse() {
        System.out.println("Каждый член семьи любит пользоваться.");
    }
}
