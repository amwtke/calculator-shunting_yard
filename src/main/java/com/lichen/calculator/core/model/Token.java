package com.lichen.calculator.core.model;

import com.lichen.calculator.core.operator.IOperator;

import java.math.BigDecimal;

/**
 * 表达式中的一个 Token，包含类型、数值（如果是数字）、操作符（如果是运算符）。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class Token {
	/**
	 * Token 类型
	 */
    public final TokenType type;
	/**
	 * Token 值（如果是数字）
	 */
    public final BigDecimal value;
    /**
	 * Token 操作符（如果是运算符）
	 */
    public final IOperator operator;

	private Token(TokenType type, BigDecimal value, IOperator operator) {
		this.type = type;
		this.value = value;
		this.operator = operator;
	}

	/**
	 * 数字 Token
	 */
	public static Token number(BigDecimal v) {
		return new Token(TokenType.NUMBER, v, null);
	}

	/**
	 * 二元运算符 Token
	 */
	public static Token operator(IOperator op) {
		return new Token(TokenType.OPERATOR, null, op);
	}

	/**
	 * 一元运算符 Token（仅正负号）
	 */
	public static Token unary(IOperator op) {
		return new Token(TokenType.UNARY, null, op);
	}

	/**
	 * 左括号 Token
	 */
	public static Token leftParen() {
		return new Token(TokenType.LEFT_PAREN, null, null);
	}

	/**
	 * 右括号 Token
	 */
	public static Token rightParen() {
		return new Token(TokenType.RIGHT_PAREN, null, null);
	}

	/**
	 * 操作符优先级（非操作符返回 -1）
	 */
    public int precedence() {
        return operator == null ? -1 : operator.precedence();
    }

	/**
	 * 是否为操作符样式（包含一元操作）
	 */
	public boolean isOperatorLike() {
		return type == TokenType.OPERATOR || type == TokenType.UNARY;
	}
}
