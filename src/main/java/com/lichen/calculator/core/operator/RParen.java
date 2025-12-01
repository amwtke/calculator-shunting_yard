package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

import static com.lichen.calculator.core.operator.PrecedenceConst.NOT_OPERATOR;

public class RParen implements IOperator {

    @Override
    public char symbol() {
        return ')';
    }

    @Override
    public int precedence() {
        return NOT_OPERATOR;
    }

    @Override
    public boolean isLeftAssociative() {
        return true;
    }

    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return null;
    }
}
