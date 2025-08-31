package app;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Blender", "Appliances", 50.0)
        );

        Map<String, Double> avgPrices = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));

        System.out.println("Середні ціни по категоріях:");
        avgPrices.forEach((category, avg) ->
                System.out.println(category + " -> " + avg));

        Optional<Map.Entry<String, Double>> maxAvgCategory = avgPrices.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        maxAvgCategory.ifPresent(entry ->
                System.out.println("\nКатегорія з найвищою середньою ціною: "
                        + entry.getKey() + " (" + entry.getValue() + ")"));
    }
}
