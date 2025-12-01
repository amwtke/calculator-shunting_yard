package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

import static com.lichen.calculator.core.operator.PrecedenceConst.MINOR_PLUS;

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
        return MINOR_PLUS;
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
