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
    IOperator LPAREN = new LParen();
    IOperator RPAREN = new RParen();
    IOperator EXPONENT = new ExpoOperator();

    static IOperator fromChar(char c) {
        if (c == PLUS.symbol()) return PLUS;
        if (c == MINUS.symbol()) return MINUS;
        if (c == MULTIPLY.symbol()) return MULTIPLY;
        if (c == DIVIDE.symbol()) return DIVIDE;
        if (c == EXPONENT.symbol()) return EXPONENT;
        throw new IllegalArgumentException("unknown op");
    }

    /**
     * 判断字符是否是支持的运算符
     */
    static boolean isOperatorChar(char c) {
        return c == PLUS.symbol() || c == MINUS.symbol() || c == MULTIPLY.symbol() || c == DIVIDE.symbol()
                || c == EXPONENT.symbol();
    }
}
