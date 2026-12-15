package com.sufra.report;

/** Reads one line of the app export: id,phone,name,zone,subtotalPiastres,status. */
public final class OrderParser {

    private OrderParser() {
    }

    public static Order parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Order line is required");
        }

        String[] parts = line.split(",", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException("Expected 6 fields, got " + parts.length);
        }

        String id = parts[0].trim();
        String phone = parts[1].trim();
        String name = parts[2].trim();
        Zone zone = Zone.valueOf(parts[3].trim());

        long subtotalPiastres;
        try {
            subtotalPiastres = Long.parseLong(parts[4].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid subtotal: " + parts[4].trim(), e);
        }

        Status status = Status.valueOf(parts[5].trim());

        Customer customer = new Customer(phone, name);
        return new Order(id, customer, zone, subtotalPiastres, status);
    }
}


