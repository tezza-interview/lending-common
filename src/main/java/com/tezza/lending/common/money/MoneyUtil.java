package com.tezza.lending.common.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyUtil {

    public static final int SCALE = 2;
    public static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private MoneyUtil() {
    }

    public static BigDecimal money(BigDecimal value) {
        if (value == null) {
            return BigDecimal.ZERO.setScale(SCALE, ROUNDING);
        }
        return value.setScale(SCALE, ROUNDING);
    }

    public static BigDecimal percentOf(BigDecimal base, BigDecimal ratePercent) {
        if (base == null || ratePercent == null) {
            return money(BigDecimal.ZERO);
        }
        return money(base.multiply(ratePercent).divide(BigDecimal.valueOf(100), SCALE + 4, ROUNDING));
    }
}