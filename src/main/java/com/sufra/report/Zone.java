package com.sufra.report;

/** Sufra's delivery zones, each with its delivery fee in piastres (EGP 1 = 100 piastres). */
public enum Zone {
    NEAR(1_500),   // EGP 15.00
    MID(2_500),    // EGP 25.00
    FAR(4_000);    // EGP 40.00

    private final long feePiastres;

    Zone(long feePiastres) {
        this.feePiastres = feePiastres;
    }

    public long feePiastres() {
        return feePiastres;
    }

    /** Turns a code from the app export into a Zone. A typo becomes a clear error, not a crash later. */
    public static Zone fromCode(String code) {
        for (Zone zone : values()) {
            if (zone.name().equals(code)) {
                return zone;
            }
        }
        throw new IllegalArgumentException("Unknown zone: " + code);
    }
}
