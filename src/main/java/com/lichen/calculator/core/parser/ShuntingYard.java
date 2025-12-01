package com.lichen.calculator.core.parser;

import com.lichen.calculator.core.model.Token;
import com.lichen.calculator.core.model.TokenType;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 中缀表达式转换为逆波兰表达式（RPN）。
 * 1) 忽略空格：跳过所有空白字符。
 * 2) 识别数字与小数：支持整数与带小数点的小数。
 * 3) 识别括号：左括号 ( 与右括号 ) 作为结构标记。
 * 4) 识别运算符：包括 +、-、*、/ 等。
 * 5) 处理一元正负：如 -3、+2.5 等。
 * 6) 校验语法合法性：括号是否匹配、运算符是否正确等。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public final class ShuntingYard {
	/**
	 * 中缀表达式的 Token 序列转换为 RPN。
	 *
	 * @param tokens 中缀 Token 列表
	 * @return RPN Token 列表
	 */
	public static List<Token> toRpn(List<Token> tokens) {
		List<Token> output = new ArrayList<>();
		Deque<Token> stack = new ArrayDeque<>();
		for (Token t : tokens) {
			if (t.type == TokenType.NUMBER) {
				output.add(t);
			} else if (t.type == TokenType.UNARY) {
				stack.push(t);
            } else if (t.type == TokenType.OPERATOR) {
                while (!stack.isEmpty()) {
                    Token top = stack.peek();
                    if (!top.isOperatorLike()) {
                        break;
                    }
                    int topPrec = top.precedence();
                    int tPrec = t.precedence();
                    boolean shouldPop = topPrec > tPrec || (topPrec == tPrec && t.operator.isLeftAssociative());
                    if (shouldPop) {
                        output.add(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(t);
			} else if (t.type == TokenType.LEFT_PAREN) {
				stack.push(t);
			} else if (t.type == TokenType.RIGHT_PAREN) {
				while (!stack.isEmpty() && stack.peek().type != TokenType.LEFT_PAREN) {
					output.add(stack.pop());
				}
				if (stack.isEmpty() || stack.peek().type != TokenType.LEFT_PAREN) {
					throw new IllegalArgumentException("paren");
				}
				stack.pop();
				// 括号闭合后立即输出可能挂起的一元运算
				while (!stack.isEmpty() && stack.peek().type == TokenType.UNARY) {
					output.add(stack.pop());
				}
			}
		}
		while (!stack.isEmpty()) {
			Token t = stack.pop();
			if (t.type == TokenType.LEFT_PAREN || t.type == TokenType.RIGHT_PAREN) {
				throw new IllegalArgumentException("paren");
			}
			output.add(t);
		}
		return output;
	}
}
