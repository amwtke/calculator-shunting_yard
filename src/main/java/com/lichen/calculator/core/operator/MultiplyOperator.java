package com.lichen.calculator.core.operator;

import java.math.BigDecimal;

import static com.lichen.calculator.core.operator.PrecedenceConst.MULTIPLY_DIVIDE;

/**
 * 测试
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class MultiplyOperator implements IOperator {

    @Override
	public char symbol() {
		return '*';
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
		return a.multiply(b);
	}
}
