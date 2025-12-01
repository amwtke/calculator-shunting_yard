package com.lichen.calculator;

import com.lichen.calculator.core.ExpressionCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NewExpressionTest {
    @Test
    void should_pass_exponent_test() {
        ExpressionCalculator c = new ExpressionCalculator();
        assertEquals(new BigDecimal("8"), c.evaluate("2^3"));
        assertEquals(new BigDecimal("16"), c.evaluate("2*2^3"));
        assertEquals(new BigDecimal("17"), c.evaluate("2*2^3+1"));
        assertEquals(new BigDecimal("5"), c.evaluate("20-2*2^3+1"));
        assertEquals(new BigDecimal("256"), c.evaluate("2^2^3"));
        assertEquals(new BigDecimal("256"), c.evaluate("2^2^(1+2)"));
    }
}
