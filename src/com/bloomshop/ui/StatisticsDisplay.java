package com.bloomshop.ui;

import com.bloomshop.model.Bouquet;
import com.bloomshop.model.OrderStatistics;
import com.bloomshop.util.ConsoleHelper;

import java.util.List;

public final class StatisticsDisplay {

    private StatisticsDisplay() {}

    public static void print(OrderStatistics stats, List<Bouquet> orders) {
        ConsoleHelper.printHeader("ORDER STATISTICS");

        if (stats.getTotalOrders() == 0) {
            System.out.println("  No orders placed yet.");
            return;
        }

        System.out.printf("  %-22s %s%n",    "Total orders:",        stats.getTotalOrders());
        System.out.printf("  %-22s $%.2f%n", "Total revenue:",       stats.getTotalRevenue());
        System.out.printf("  %-22s $%.2f%n", "Average price:",       stats.getAveragePrice());
        System.out.printf("  %-22s $%.2f%n", "Minimum price:",       stats.getMinPrice());
        System.out.printf("  %-22s $%.2f%n", "Maximum price:",       stats.getMaxPrice());
        System.out.printf("  %-22s $%.2f%n", "Price range:",         stats.getPriceRange());
        System.out.printf("  %-22s %s%n",    "Most popular flower:", stats.getMostPopularFlower());
        System.out.printf("  %-22s %s%n",    "Most popular color:",  stats.getMostPopularColor());

        ConsoleHelper.printSeparator();
        System.out.println("  ORDER HISTORY");
        ConsoleHelper.printSeparator();

        for (int i = 0; i < orders.size(); i++) {
            System.out.printf("  #%-3d %s%n", i + 1, orders.get(i).toReceiptLine());
        }
    }
}
