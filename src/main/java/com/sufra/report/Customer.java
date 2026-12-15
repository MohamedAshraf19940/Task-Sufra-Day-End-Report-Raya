package com.sufra.report;

import java.util.Objects;

/** A Sufra customer. Two customers with the same phone number are the same customer. */
public final class Customer {

    private final String phone;
    private final String name;

    public Customer(String phone, String name) {
        if (phone == null || !phone.matches("\\d{11}")) {
            throw new IllegalArgumentException("Phone must be 11 digits: " + phone);
        }
        this.phone = phone;
        this.name = name == null ? "" : name.trim();
    }

    public String phone() {
        return phone;
    }

    public String name() {
        return name;
    }

    /** 01012345678 becomes 010****5678. */
    public String masked() {
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    @Override
    public String toString() {
        return name + " (" + masked() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Customer other = (Customer) o;
        return Objects.equals(this.phone, other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.phone);
    }
}