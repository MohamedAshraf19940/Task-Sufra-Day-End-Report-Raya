package com.sufra.report;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/** A small generic helper: works for orders, customers or anything else. */
public final class Lists {

    private Lists() {
    }

    /**
     * The first n items in the given order, as a list nobody can change.
     * The input is never changed. n bigger than the size gives everything.
     */
    public static <T> List<T> topN(Collection<? extends T> items, Comparator<? super T> order, int n) {
       if (n <= 0 || items == null || items.isEmpty() ){
           return List.of();
       }
       List<T> sorted = new ArrayList<>(items);
       sorted.sort(order);
       int limit = Math.min(n , sorted.size());
       return List.copyOf(sorted.subList(0 , limit));
    }
}
