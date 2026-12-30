package com.lin.demo;

/**
 * 订单折扣计算：满 100 元打 9 折，满 200 元打 8 折，其余不打折。
 * 金额单位为分，返回折后金额（分），向下取整。
 */
public class DiscountCalculator {

    public long discountedTotalCents(long totalCents) {
        if (totalCents < 0) {
            throw new IllegalArgumentException("totalCents must not be negative");
        }
        if (totalCents >= 20_000) {
            return totalCents * 80 / 100;
        }
        if (totalCents >= 10_000) {
            return totalCents * 90 / 100;
        }
        return totalCents;
    }
}
