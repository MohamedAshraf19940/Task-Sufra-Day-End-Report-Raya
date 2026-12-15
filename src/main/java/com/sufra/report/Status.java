package com.sufra.report;

/** An order moves PLACED, then PREPARING, then OUT, then DELIVERED. */
public enum Status {
    PLACED, PREPARING, OUT, DELIVERED;

    /** Turns a code from the app export into a Status. */
    public static Status fromCode(String code) {
        for (Status status : values()) {
            if (status.name().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + code);
    }
}
