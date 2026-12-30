package com.lin.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void belowThresholdNoDiscount() {
        assertEquals(9_999, calculator.discountedTotalCents(9_999));
    }

    @Test
    void exactlyOneHundredYuanGetsTenPercentOff() {
        // 满 100 元（含恰好 100 元）应打 9 折：10000 -> 9000
        assertEquals(9_000, calculator.discountedTotalCents(10_000));
    }

    @Test
    void aboveOneHundredYuanGetsTenPercentOff() {
        assertEquals(13_500, calculator.discountedTotalCents(15_000));
    }

    @Test
    void exactlyTwoHundredYuanGetsTwentyPercentOff() {
        assertEquals(16_000, calculator.discountedTotalCents(20_000));
    }

    @Test
    void negativeTotalRejected() {
        assertThrows(IllegalArgumentException.class, () -> calculator.discountedTotalCents(-1));
    }
}
