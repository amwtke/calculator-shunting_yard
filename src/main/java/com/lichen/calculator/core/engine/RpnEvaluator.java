package com.lichen.calculator.core.engine;

import com.lichen.calculator.core.model.Token;
import com.lichen.calculator.core.model.TokenType;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * RPN 表达式求值器，负责计算逆波兰表达式的数值结果。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public final class RpnEvaluator {

	/**
	 * 计算 RPN 序列的数值。
	 *
	 * @param rpn 逆波兰表达式的 Token 列表
	 * @return 计算得到的 BigDecimal 值
	 */
	public static BigDecimal eval(List<Token> rpn) {
		Deque<BigDecimal> stack = new ArrayDeque<>();
		for (Token t : rpn) {
			if (t.type == TokenType.NUMBER) {
				stack.push(t.value);
            } else if (t.type == TokenType.UNARY) {
                BigDecimal a = pop(stack);
                if (t.operator.symbol() == '-') {
                    stack.push(a.negate());
                } else {
                    stack.push(a);
                }
            } else if (t.type == TokenType.OPERATOR) {
                BigDecimal b = pop(stack);
                BigDecimal a = pop(stack);
                stack.push(t.operator.apply(a, b));
            }
		}
		if (stack.size() != 1) {
			throw new IllegalArgumentException("eval");
		}
		return stack.pop();
	}

	/**
	 * 从栈安全弹出一个数值
	 */
	private static BigDecimal pop(Deque<BigDecimal> stack) {
		if (stack.isEmpty()) {
			throw new IllegalArgumentException("stack underflow");
		}
		return stack.pop();
	}
}
