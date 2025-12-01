package com.lichen.calculator.core.operator;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static com.lichen.calculator.core.operator.PrecedenceConst.MULTIPLY_DIVIDE;

/**
 * 测试
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class DivideOperator implements IOperator {
    private static final int SCALE = 10;
    @Override
    public char symbol() {
        return '/';
    }

    @Override
    public int precedence() {
        return MULTIPLY_DIVIDE;
    }

    @Override
    public boolean isLeftAssociative() {
        return true;
    }

    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("divide by zero");
        }
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
    }
}
