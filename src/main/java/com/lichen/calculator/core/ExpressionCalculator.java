package com.lichen.calculator.core;

import com.lichen.calculator.core.engine.RpnEvaluator;
import com.lichen.calculator.core.lexer.Lexer;
import com.lichen.calculator.core.model.Token;
import com.lichen.calculator.core.parser.ShuntingYard;

import java.math.BigDecimal;
import java.util.List;

/**
 * 表达式计算门面，负责编排完整的计算流水线：
 * 1) 词法分析：字符串 -> Token 列表
 * 2) 语法转换：中缀 -> 逆波兰表达式（RPN）
 * 3) 求值：RPN -> BigDecimal 结果
 * 对外仅暴露 evaluate 方法，隐藏内部实现细节，便于扩展与测试。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class ExpressionCalculator {
	/**
	 * 计算一个中缀表达式的数值结果。
	 *
	 * @param expression 中缀表达式字符串（允许括号与小数，支持正负数）
	 * @return 计算结果，移除多余尾零以保证输出可读性
	 * @throws IllegalArgumentException 词法/语法错误（如括号不匹配、非法字符等）
	 * @throws ArithmeticException      除零错误
	 */
	public BigDecimal evaluate(String expression) {
		List<Token> tokens = Lexer.tokenize(expression);
		List<Token> rpn = ShuntingYard.toRpn(tokens);
		return RpnEvaluator.eval(rpn).stripTrailingZeros();
	}
}
