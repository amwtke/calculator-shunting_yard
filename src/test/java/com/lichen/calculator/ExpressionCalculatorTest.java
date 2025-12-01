package com.lichen.calculator;

import com.lichen.calculator.core.ExpressionCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpressionCalculatorTest {
	@Test
	void basicArithmetic() {
		ExpressionCalculator c = new ExpressionCalculator();
		assertEquals(new BigDecimal("3"), c.evaluate("1+2"));
		assertEquals(new BigDecimal("7"), c.evaluate("2*2+3"));
		assertEquals(new BigDecimal("22"), c.evaluate("4*(5+6)/2"));
        assertEquals(new BigDecimal("16"), c.evaluate("2^2^2"));
	}

	@Test
	void longExpressionPerformance() {
		ExpressionCalculator c = new ExpressionCalculator();
		String e = "4*(5+6)/2+4*(5+6)/2+4*(5+6)/2+4*(5+6)/2+4*(5+6)/2+4*(5+6)/2";
		assertEquals(new BigDecimal("132"), c.evaluate(e));
	}

	@Test
	void decimalDivisionWithRounding() {
		ExpressionCalculator c = new ExpressionCalculator();
		BigDecimal v = c.evaluate("1/3");
		assertEquals(new BigDecimal("0.3333333333"), v);
	}

	@Test
	void unaryPlusMinus() {
		ExpressionCalculator c = new ExpressionCalculator();
		assertEquals(new BigDecimal("-1"), c.evaluate("-1"));
		assertEquals(new BigDecimal("1"), c.evaluate("+1"));
		assertEquals(new BigDecimal("2"), c.evaluate("-3+(+5)"));
	}

	@Test
	void divideByZero() {
		ExpressionCalculator c = new ExpressionCalculator();
		assertThrows(ArithmeticException.class, () -> c.evaluate("1/0"));
	}

	@Test
	void syntaxErrors() {
		ExpressionCalculator c = new ExpressionCalculator();
		assertThrows(IllegalArgumentException.class, () -> c.evaluate("1+2/(3"));
		assertThrows(IllegalArgumentException.class, () -> c.evaluate("1=+3"));
		assertThrows(IllegalArgumentException.class, () -> c.evaluate("(1+2))"));
	}
}
