package com.sufra.report;

import java.util.Locale;

/** Money is always a long number of piastres. This only formats it for people. */
public final class Money {

    private Money() {
    }

    /** 31499 becomes "EGP 314.99". Locale.ROOT keeps Western digits on any laptop. */
    public static String egp(long piastres) {
        return String.format(Locale.ROOT, "EGP %d.%02d", piastres / 100, piastres % 100);
    }
}
