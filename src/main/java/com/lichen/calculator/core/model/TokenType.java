package com.lichen.calculator.core.model;

/**
 * Token 类型枚举：用于描述词法阶段产出的令牌类别。
 */

public enum TokenType {
    // 数字
	NUMBER,
	// 运算符
	OPERATOR,
    // 左括号
	LEFT_PAREN,
    // 右括号
	RIGHT_PAREN,
    // 一元运算符（正负号）
	UNARY
}
