package com.lichen.calculator;

import com.lichen.calculator.core.ExpressionCalculator;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * 应用程序主入口
 * 负责处理命令行参数、读取输入文件、计算表达式结果、写入输出文件。
 *
 * @author lichen
 * @since 2025/11/27
 **/
public class App {
    static class PathPair {
        final File input;
        final File output;
        PathPair(File input, File output) { this.input = input; this.output = output; }
    }

    private static PathPair preparePaths(String inputArg, String outputArg) {
        File in = new File(inputArg != null ? inputArg : "input.txt");
        if (in.isDirectory()) {
            in = new File(in, "input.txt");
        }
        if (!in.exists()) {
            File parent = in.getAbsoluteFile().getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try { in.createNewFile(); } catch (IOException ignored) {}
        }

        File out = new File(outputArg != null ? outputArg : "output.txt");
        if (out.isDirectory()) {
            out = new File(out, "output.txt");
        }
        File outDir = out.getAbsoluteFile().getParentFile();
        if (outDir != null && !outDir.exists()) {
            outDir.mkdirs();
        }
        try {
            Path outPath = Paths.get(out.getPath());
            if (Files.exists(outPath)) {
                Path prev = outPath.resolveSibling("output.prev.txt");
                Files.copy(outPath, prev, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ignored) {}
        return new PathPair(in, out);
    }
    public static void main(String[] args) {
        PathPair p = preparePaths(args.length > 0 ? args[0] : "input.txt",
                                  args.length > 1 ? args[1] : "output.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(p.input));
             BufferedWriter writer = new BufferedWriter(new FileWriter(p.output))) {
			String line;
			ExpressionCalculator calculator = new ExpressionCalculator();
			while ((line = reader.readLine()) != null) {
				String expr = normalizeLine(line);
				if (expr.isEmpty()) {
					writer.write("Error:语法错误！");
					writer.newLine();
					continue;
				}
				try {
					BigDecimal result = calculator.evaluate(expr);
					writer.write(format(result));
				} catch (ArithmeticException e) {
					writer.write("Error:不能除0");
				} catch (IllegalArgumentException e) {
					writer.write("Error:语法错误！");
				}
				writer.newLine();
			}
		} catch (IOException e) {
			System.err.println(e.getMessage());
			System.exit(1);
		}
	}

	/**
	 * 标准化输入行，移除首尾空格、等号后缀、多余空格。
	 *
	 * @param line 输入行字符串
	 * @return 标准化后的表达式字符串
	 */
	private static String normalizeLine(String line) {
		if (line == null) {
			return "";
		}
		String s = line.trim();
		if (s.endsWith("=")) {
			s = s.substring(0, s.length() - 1);
		}
		return s.replaceAll("\\s+", "");
	}

    /**
     * 格式化 BigDecimal 数值，移除多余尾零，转换为普通字符串表示。
     *
     * @param value 待格式化的 BigDecimal 数值
     * @return 格式化后的字符串表示
     */
	private static String format(BigDecimal value) {
		BigDecimal v = value.stripTrailingZeros();
		return v.toPlainString();
	}
}
