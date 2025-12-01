package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

/**
 * 测试
 *
 * @author lichen
 * @since 2025/11/27
 **/
public interface IOperator {
    /**
     * 操作符符号
     */
    char symbol();
    /**
     * 操作符优先级
     */
    int precedence();
    /**
     * 是否左关联
     */
    boolean isLeftAssociative();

    BigDecimal apply(BigDecimal a, BigDecimal b);

    IOperator PLUS = new PlusOperator();
    IOperator MINUS = new MinusOperator();
    IOperator MULTIPLY = new MultiplyOperator();
    IOperator DIVIDE = new DivideOperator();

    static IOperator fromChar(char c) {
        if (c == '+') return PLUS;
        if (c == '-') return MINUS;
        if (c == '*') return MULTIPLY;
        if (c == '/') return DIVIDE;
        throw new IllegalArgumentException("unknown op");
    }
}
