package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

/**
 * 测试
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class MinusOperator implements IOperator {

    @Override
    public char symbol() {
        return '-';
    }

    @Override
    public int precedence() {
        return 1;
    }

    @Override
    public boolean isLeftAssociative() {
        return true;
    }

    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
}
