package com.sufra.report;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Three given tests. They fail on the starter: that is the point. Make them pass,
 * then write your own tests next to them (Step 6). Do not delete these three.
 */
class GivenTest {

    @Test
    void samePhoneWithAnotherSpellingIsTheSameCustomer() {
        Customer mona = new Customer("01255501234", "Mona Adel");
        Customer monaAgain = new Customer("01255501234", "mona adel");

        assertEquals(mona, monaAgain);
        assertEquals(mona.hashCode(), monaAgain.hashCode());
    }

    @Test
    void parsesAValidLine() {
        Order order = OrderParser.parse("SF-2001,01012345678,Aya Hassan,NEAR,23000,DELIVERED");

        assertAll(
                () -> assertEquals("SF-2001", order.id()),
                () -> assertEquals("01012345678", order.customer().phone()),
                () -> assertEquals(Zone.NEAR, order.zone()),
                () -> assertEquals(23_000, order.subtotalPiastres()),
                () -> assertEquals(Status.DELIVERED, order.status()));
    }

    @Test
    void topNSortsAndKeepsTheFirstN() {
        List<Integer> top = Lists.topN(List.of(5, 1, 4, 2), Comparator.<Integer>reverseOrder(), 2);
        assertEquals(List.of(5, 4), top);
    }
}
