package com.sufra.report;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/** Sufra's end-of-day report, built from the app's orders export. */
public final class DayEndReport {

    private final List<Order> orders;
    private final List<String> rejected;
    private final int duplicatesSkipped;

    private DayEndReport(List<Order> orders, List<String> rejected, int duplicatesSkipped) {
        this.orders = List.copyOf(orders);
        this.rejected = List.copyOf(rejected);
        this.duplicatesSkipped = duplicatesSkipped;
    }

    /** Reads every line: a bad line is rejected with its reason, an order id sent twice counts once. */
    public static DayEndReport of(List<String> lines) {
        List<Order> validOrders = new ArrayList<>();
        List<String> rejectedLines = new ArrayList<>();
        Set<String> seenOrderIds = new HashSet<>();
        int duplicates = 0;

        if (lines != null) {
            for (int i = 0; i < lines.size(); i++) {
                int lineNumber = i + 1;
                String line = lines.get(i);
                try {
                    Order parsed = OrderParser.parse(line);
                    if (!seenOrderIds.add(parsed.id())) {
                        duplicates++;
                    } else {
                        validOrders.add(parsed);
                    }
                } catch (RuntimeException ex) {
                    rejectedLines.add("line " + lineNumber + ": " + ex.getMessage());
                }
            }
        }

        return new DayEndReport(validOrders, rejectedLines, duplicates);
    }

    /** Every valid order once, in the order of the export. */
    public List<Order> orders() {
        return orders;
    }

    /** "line 8: Phone must be 11 digits: 0101234567", one per bad line. */
    public List<String> rejected() {
        return rejected;
    }

    public int duplicatesSkipped() {
        return duplicatesSkipped;
    }

    public List<Order> delivered() {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.status() == Status.DELIVERED) {
                result.add(order);
            }
        }
        return List.copyOf(result);
    }

    /** Revenue of delivered orders per zone, in piastres: every zone is listed, in the enum's order. */
    public Map<Zone, Long> revenueByZone() {
        EnumMap<Zone, Long> totals = new EnumMap<>(Zone.class);
        for (Zone zone : Zone.values()) {
            totals.put(zone, 0L);
        }
        for (Order order : delivered()) {
            Zone zone = order.zone();
            totals.put(zone, totals.get(zone) + order.totalPiastres());
        }
        return Map.copyOf(totals);
    }

    public long totalRevenue() {
        long sum = 0L;
        for (Order order : delivered()) {
            sum += order.totalPiastres();
        }
        return sum;
    }

    /** Every customer once, however their name was typed. */
    public Set<Customer> customers() {
        Set<Customer> uniqueCustomers = new LinkedHashSet<>();
        for (Order order : orders) {
            uniqueCustomers.add(order.customer());
        }
        return Set.copyOf(uniqueCustomers);
    }

    /** Customers with two or more orders: most orders first, then by phone number. */
    public List<CustomerCount> repeatCustomers() {
        Map<Customer, Integer> counts = new HashMap<>();
        for (Order order : orders) {
            counts.merge(order.customer(), 1, Integer::sum);
        }

        List<CustomerCount> repeats = new ArrayList<>();
        for (Map.Entry<Customer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() >= 2) {
                repeats.add(new CustomerCount(entry.getKey(), entry.getValue()));
            }
        }

        repeats.sort(
                Comparator.comparingInt(CustomerCount::orders).reversed()
                        .thenComparing(c -> c.customer().phone())
        );
        return List.copyOf(repeats);
    }

    /** The n biggest delivered orders, using Order.BIGGEST_FIRST. */
    public List<Order> topDelivered(int n) {
        if (n <= 0) {
            return List.of();
        }
        List<Order> sorted = new ArrayList<>(delivered());
        sorted.sort(Order.BIGGEST_FIRST);
        int limit = Math.min(n, sorted.size());
        return List.copyOf(sorted.subList(0, limit));
    }

    /** Orders not delivered yet, first in, first out. */
    public Queue<Order> openOrders() {
        Queue<Order> queue = new ArrayDeque<>();
        for (Order order : orders) {
            if (order.status() != Status.DELIVERED) {
                queue.add(order);
            }
        }
        return queue;
    }
}