package com.lichen.calculator.core.lexer;

import com.lichen.calculator.core.model.Token;
import com.lichen.calculator.core.model.TokenType;
import com.lichen.calculator.core.operator.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.lichen.calculator.core.operator.IOperator.*;

/**
 * 词法分析器，负责将表达式字符串分解为 Token 列表。
 * 1) 忽略空格：跳过所有空白字符。
 * 2) 识别数字与小数：支持整数与带小数点的小数。
 * 3) 识别括号：左括号 ( 与右括号 ) 作为结构标记。
 * 4) 识别运算符：包括 +、-、*、/ 等。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public final class Lexer {

    public static final char DOT = '.';
    public static final String STRING_DOT = ".";

    /**
     * 将表达式字符串分解为 Token 列表，并进行基础合法性校验。
     *
     * @param s 原始表达式字符串
     * @return Token 列表
     */
    public static List<Token> tokenize(String s) {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        Token prev = null;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }
            // 解析数字与小数：允许单个小数点，禁止重复的小数点
            if (Character.isDigit(c) || c == DOT) {
                int start = i;
                boolean dotSeen = c == DOT;
                i++;
                while (i < s.length()) {
                    char d = s.charAt(i);
                    if (Character.isDigit(d)) {
                        i++;
                        continue;
                    }
                    if (d == DOT) {
                        if (dotSeen) {
                            throw new IllegalArgumentException("invalid number");
                        }
                        dotSeen = true;
                        i++;
                        continue;
                    }
                    break;
                }
                String num = s.substring(start, i);
                if (num.equals(STRING_DOT)) {
                    throw new IllegalArgumentException("invalid number");
                }
                tokens.add(Token.number(new BigDecimal(num)));
                prev = tokens.get(tokens.size() - 1);
                continue;
            }
            // 左括号作为结构标记，参与后续校验
            if (c == LPAREN.symbol()) {
                tokens.add(Token.leftParen());
                prev = tokens.get(tokens.size() - 1);
                i++;
                continue;
            }
            // 右括号作为结构标记，参与后续校验
            if (c == RPAREN.symbol()) {
                tokens.add(Token.rightParen());
                prev = tokens.get(tokens.size() - 1);
                i++;
                continue;
            }
            // 运算符解析，同时识别一元 +/-：其前一个 Token 为起始/运算符/左括号时视为一元
            if (isOperatorChar(c)) {
                IOperator currentOp = IOperator.fromChar(c);
                if (isUnaryPreToken(prev) && !(isOpMinusOrPlus(currentOp))) {
                    throw new IllegalArgumentException("operator position");
                }
                if (isUnaryOp(currentOp, prev)) {
                    tokens.add(Token.unary(currentOp));
                } else {
                    tokens.add(Token.operator(currentOp));
                }
                prev = tokens.get(tokens.size() - 1);
                i++;
                continue;
            }
            throw new IllegalArgumentException("invalid char");
        }
        // 基础结构合法性校验（括号匹配、运算符序列等）
        validateTokens(tokens);
        return tokens;
    }

    private static boolean isUnaryOp(IOperator op, Token prev) {
        return isOpMinusOrPlus(op) && isUnaryPreToken(prev);
    }

    private static boolean isOpMinusOrPlus(IOperator op) {
        return op.symbol() == PLUS.symbol() || op.symbol() == MINUS.symbol();
    }

    /**
     * 判断当前运算符是否作为一元正负号出现：
     * 上一个 Token 为 null/运算符/一元/左括号时，当前 +/- 视为一元。
     */
    private static boolean isUnaryPreToken(Token prev) {
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.UNARY || prev.type == TokenType.LEFT_PAREN;
    }

    /**
     * 对词法结果进行基础校验：括号匹配、操作符与括号相邻关系、尾随操作符等。
     */
    private static void validateTokens(List<Token> tokens) {
        if (tokens.isEmpty()) {
            throw new IllegalArgumentException("empty");
        }
        int balance = 0;
        Token last = null;
        for (Token t : tokens) {
            if (t.type == TokenType.LEFT_PAREN) {
                balance++;
            } else if (t.type == TokenType.RIGHT_PAREN) {
                balance--;
                if (balance < 0) {
                    throw new IllegalArgumentException("paren");
                }
            }
            if (last != null) {
                if ((last.type == TokenType.OPERATOR && t.type == TokenType.OPERATOR) ||
                        (last.type == TokenType.OPERATOR && t.type == TokenType.RIGHT_PAREN) ||
                        (last.type == TokenType.UNARY && t.type == TokenType.OPERATOR) ||
                        (last.type == TokenType.LEFT_PAREN && t.type == TokenType.OPERATOR && t.operator.symbol() != '+' && t.operator.symbol() != '-')) {
                    throw new IllegalArgumentException("seq");
                }
            }
            last = t;
        }
        if (balance != 0) {
            throw new IllegalArgumentException("paren");
        }
        if (last.type == TokenType.OPERATOR || last.type == TokenType.UNARY) {
            throw new IllegalArgumentException("trail op");
        }
    }
}
