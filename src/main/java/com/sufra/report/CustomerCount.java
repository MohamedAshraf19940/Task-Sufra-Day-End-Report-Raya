package com.sufra.report;

/** A customer and how many orders they placed today. */
public record CustomerCount(Customer customer, int orders) {
}
