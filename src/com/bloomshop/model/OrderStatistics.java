package com.bloomshop.model;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public final class OrderStatistics {

    private final int    totalOrders;
    private final double totalRevenue;
    private final double averagePrice;
    private final double minPrice;
    private final double maxPrice;
    private final double priceRange;
    private final String mostPopularFlower;
    private final String mostPopularColor;

    private OrderStatistics(List<Bouquet> orders) {
        totalOrders  = orders.size();
        totalRevenue = orders.stream().mapToDouble(Bouquet::getTotalPrice).sum();

        OptionalDouble min = orders.stream().mapToDouble(Bouquet::getTotalPrice).min();
        OptionalDouble max = orders.stream().mapToDouble(Bouquet::getTotalPrice).max();

        minPrice     = min.orElse(0);
        maxPrice     = max.orElse(0);
        priceRange   = maxPrice - minPrice;
        averagePrice = totalOrders > 0 ? totalRevenue / totalOrders : 0;

        mostPopularFlower = orders.stream()
                .collect(Collectors.groupingBy(b -> b.getFlower().getDisplayName(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");

        mostPopularColor = orders.stream()
                .collect(Collectors.groupingBy(b -> b.getColor().getDisplayName(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }

    public static OrderStatistics from(List<Bouquet> orders) {
        return new OrderStatistics(orders);
    }

    public int    getTotalOrders()       { return totalOrders; }
    public double getTotalRevenue()      { return totalRevenue; }
    public double getAveragePrice()      { return averagePrice; }
    public double getMinPrice()          { return minPrice; }
    public double getMaxPrice()          { return maxPrice; }
    public double getPriceRange()        { return priceRange; }
    public String getMostPopularFlower() { return mostPopularFlower; }
    public String getMostPopularColor()  { return mostPopularColor; }
}
