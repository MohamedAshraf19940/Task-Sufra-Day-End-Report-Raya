package com.sufra.report;

import java.util.Comparator;

/** One Sufra order. A record: immutable, with equals, hashCode and toString written for us. */
public record Order(String id, Customer customer, Zone zone, long subtotalPiastres, Status status) {

    /** Orders of EGP 300.00 or more deliver for free. */
    public static final long FREE_DELIVERY_FROM = 30_000;

    public static final Comparator<Order> BIGGEST_FIRST = (a, b) -> {
        int byTotal = Long.compare(b.totalPiastres(), a.totalPiastres());
        if (byTotal != 0) {
            return byTotal;
        }
        return a.id().compareTo(b.id());
    };

   // public static final Comparator<Order> BIGGEST_FIRST = (a, b) -> {
     //   throw new UnsupportedOperationException("TODO Step 5: Order.BIGGEST_FIRST");
    //};

    public Order {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Order id is required");
        }
        if (customer == null || zone == null || status == null) {
            throw new IllegalArgumentException("Order fields must not be null");
        }
        if (subtotalPiastres <= 0) {
            throw new IllegalArgumentException("Subtotal must be positive: " + subtotalPiastres);
        }
    }

    public long deliveryFeePiastres() {
        if (subtotalPiastres >= FREE_DELIVERY_FROM) {
            return 0L;
        }
        return zone.feePiastres();
    }

    public long totalPiastres() {
        return subtotalPiastres + deliveryFeePiastres();
    }
}