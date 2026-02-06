package lesson17;

import java.util.*;

public class Fridge {
    private Map<String, Integer> products = new HashMap<>();

    public void addProduct(String product, int weight) {
        if (products.containsKey(product)) {
            int currentWeight = products.get(product);
            products.put(product, currentWeight + weight);
        } else {
            products.put(product, weight);
        }
    }

    public void takeProduct(String product, int weight) {
        if (products.containsKey(product)) {
            int currentWeight = products.get(product);
            if (currentWeight > weight) {
                products.put(product, currentWeight - weight);
            } else {
                products.remove(product);
            }
        }

        for (String key : products.keySet()) {
            System.out.println(key + " - " + products.get(key));
        }
    }

    public void printWeightAllProducts() {
        int currentWeight = 0;
        for (String key : products.keySet()) {
            currentWeight += products.get(key);
        }
        System.out.println(currentWeight);
    }

    public void printWeightProduct(String product) {
        System.out.println(products.get(product));
    }

    public void printLeastWeightProduct() {
        TreeSet<Map.Entry<String, Integer>> productNames = new TreeSet<>(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                if (!o1.getValue().equals(o2.getValue())) {
                    return o1.getValue() - o2.getValue();
                }
                return 0;
            }
        });
        productNames.addAll(products.entrySet());

        if (!productNames.isEmpty()) {
            System.out.println(productNames.first().getKey() + " - " + productNames.first().getValue());
        }
    }

    public void printMostWeightProduct() {
        TreeSet<Map.Entry<String, Integer>> productNames = new TreeSet<>(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                if (!o1.getValue().equals(o2.getValue())) {
                    return o1.getValue() - o2.getValue();
                }
                return 0;
            }
        });
        productNames.addAll(products.entrySet());

        if (!productNames.isEmpty()) {
            System.out.println(productNames.last().getKey() + " - " + productNames.last().getValue());
        }
    }

    public void printAllProductsFromZToA() {
        Set<String> productNames = new TreeSet<>(Comparator.reverseOrder());
        productNames.addAll(products.keySet());
        productNames.forEach(productName -> System.out.println(productName + " - " + products.get(productName)));
    }

    public void printAllProductsWeightDesc() {
        TreeSet<Map.Entry<String, Integer>> productNames = new TreeSet<>(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                if (!o1.getValue().equals(o2.getValue())) {
                    return o2.getValue() - o1.getValue();
                }
                return 0;
            }
        });
        productNames.addAll(products.entrySet());

        for (Map.Entry<String, Integer> productName : productNames) {
            System.out.println(productName.getKey() + " - " + productName.getValue());
        }
    }
}
