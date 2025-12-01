package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

import static com.lichen.calculator.core.operator.PrecedenceConst.EXPONENT_OP;

public class ExpoOperator implements IOperator {
    @Override
    public char symbol() {
        return '^';
    }

    @Override
    public int precedence() {
        return EXPONENT_OP;
    }

    @Override
    public boolean isLeftAssociative() {
        return false;
    }

    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (!isPositiveInteger(a) || !isPositiveInteger(b)) {
            throw new IllegalArgumentException("exponent requires positive integers");
        }
        BigDecimal base = a.stripTrailingZeros();
        int exponent = b.stripTrailingZeros().intValueExact();
        return base.pow(exponent);
    }

    private boolean isPositiveInteger(BigDecimal v) {
        BigDecimal normalized = v.stripTrailingZeros();
        return normalized.compareTo(BigDecimal.ZERO) > 0 && normalized.scale() <= 0;
    }
}
