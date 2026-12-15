package com.sufra.report;

import java.util.Map;

/** Prints Sufra's end-of-day report for the sample export. Do not change this file. */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        DayEndReport report = DayEndReport.of(SampleData.lines());

        System.out.println("Sufra day-end report, 7 December 2026");
        System.out.println("Orders: " + report.orders().size()
                + " (duplicates skipped: " + report.duplicatesSkipped()
                + ", rejected: " + report.rejected().size() + ")");
        for (String reason : report.rejected()) {
            System.out.println("  rejected " + reason);
        }

        System.out.println("Revenue by zone, delivered orders only:");
        for (Map.Entry<Zone, Long> entry : report.revenueByZone().entrySet()) {
            System.out.println("  " + String.format("%-5s", entry.getKey()) + " " + Money.egp(entry.getValue()));
        }
        System.out.println("  Total " + Money.egp(report.totalRevenue()));

        System.out.println("Customers: " + report.customers().size());
        System.out.println("Repeat customers:");
        for (CustomerCount count : report.repeatCustomers()) {
            System.out.println("  " + count.customer() + ": " + count.orders() + " orders");
        }

        System.out.println("Top 5 delivered orders:");
        int rank = 1;
        for (Order order : report.topDelivered(5)) {
            System.out.println("  " + rank + ". " + order.id() + " " + Money.egp(order.totalPiastres()));
            rank++;
        }

        System.out.println("Open orders, first in first out:");
        for (Order order : report.openOrders()) {
            System.out.println("  " + order.id() + " " + order.status());
        }
    }
}
