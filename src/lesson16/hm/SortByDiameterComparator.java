package lesson16.hm;

import lesson16.Coin;

import java.util.Comparator;

public class SortByDiameterComparator implements Comparator<Coin> {
    @Override
    public int compare(Coin o1, Coin o2) {
        //затем сортируем по диаметру от большего к меньшему
        if (o1.getDiameter() != o2.getDiameter()) {
            return Double.compare(o2.getDiameter(), o1.getDiameter());
        }

        //сначала сортируем по году от меньшего к большему
        if (o1.getYear() != o2.getYear()) {
            return o1.getYear() - o2.getYear();
        }

        //затем сортируем по металлу по возрастанию (От А до Я, от A до Z)
        if (!o1.getMetalName().equals(o2.getMetalName())) {
            return o1.getMetalName().compareTo(o2.getMetalName());
        }

        //затем сортируем по номиналу от меньшего к большему
        if (o1.getNominal() != o2.getNominal()) {
            return o1.getNominal() - o2.getNominal();
        }
        return 0;
    }
}
