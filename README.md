# 计算器 Demo 说明文档

## 需求理解

针对邮件内容的理解，我先简单说明一下思路：

> 必须有一种方法通过文本文件向应用程序提供输入数据与输出

通过命令行参数指定输入文件路径与输出文件路径，并对输入文件路径进行校验，默认分别为 `input.txt` 与 `output.txt`。

> 你应该提供足够的证据证明你的解决方案是完整的，说明它与所提供的测试数据相符

根据工作要求中提到的TDD，我在实现过程中采用了TDD的方式，即先编写测试用例，再根据测试用例实现功能，确保每个功能点都被测试到。

> 您不能使用任何外部库来解决此问题，但可以使用外部库或工具来进行构建或测试

只是用jdk的标准库实现，没有使用任何外部库，但是使用了Maven来管理项目依赖与构建，并使用JUnit 5来编写测试用例。

> 具备足够好的性能，扩展能力，可维护能力与稳定性

- 性能：采用无状态的求值器，并发友好，天然线程安全，易于横向扩展，可以分批分片多节点多线程执行。
- 扩展能力：运算符可通过 `Operator` 接口扩展。
- 可维护能力：代码结构清晰，每个模块职责分明，易于维护与扩展。
- 稳定性：通过 JUnit 5 测试用例覆盖所有功能点，确保代码质量与稳定性。maven 配合 ci/cd 流程流程编排，可以在持续集成中执行测试用例，保证每次代码提交都能通过测试，从而提高代码质量与可维护性。



## 核心设计

- 采用词法分析 + Shunting-Yard 算法，将中缀表达式转换为逆波兰表达式，再栈计算。
- 使用 ArrayDeque 实现栈，可高效支持词法分析与 Shunting-Yard 算法，整体时间复杂度为 O(n)。相比已废弃的 Stack 类，ArrayDeque 性能更优、设计更合理。
- 运算基于 `BigDecimal`，保证小数精度与可控的格式化输出。
- 运算符抽象为可扩展的 `Operator`，通过优先级与结合性控制解析过程。
- 错误识别覆盖：不合法字符、括号不匹配、运算符位置错误、栈下溢、除零。

**关键实现类与接口：**

- 词法分析与校验：`com.lichen.calculator.core.lexer.Lexer`
- 中缀转 RPN：`com.lichen.calculator.core.parser.ShuntingYard`
- RPN 求值：`com.lichen.calculator.core.engine.RpnEvaluator`
- 词法分析生成的 Token 模型：`com.lichen.calculator.core.model.Token`
- 运算符接口：`com.lichen.calculator.core.operator.IOperator`

## 实现效果

- 输入以行为单位，表达式末尾可带一个 `=`。
- 支持 `+ - * /`、括号 `()`、小数，支持一元正负号（如 `-3+(+2)`）。
- 除零报错：输出 `Error:不能除0`。
- 语法错误统一输出：`Error:语法错误！`。
- 输出结果：保留 10 位小数，末尾多余的零舍去（如 `12.3000` 输出为 `12.3`）。

## 扩展能力

- 新增二元运算：在 `com.lichen.calculator.core.operator` 包新增实现类（如 `PowerOperator`），并在 `IOperator.fromChar(char)` 注册；优先级与结合性由实现类的 `precedence()/isLeftAssociative()` 定义。

## 运行方法

1. 安装 JDK（已在本地使用 `OpenJDK 17` 验证）。
2. 使用 Maven 构建与测试：
   ```bash
   mvn test
   ```
   测试通过可以看到类似如下输出：
   ``` log
   [INFO] -------------------------------------------------------
   [INFO]  T E S T S
   [INFO] -------------------------------------------------------
   [INFO] Running com.lichen.calculator.AppTest
   [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.057 s -- in com.lichen.calculator.AppTest
   [INFO] Running com.lichen.calculator.ExpressionCalculatorTest
   [INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.010 s -- in com.lichen.calculator.ExpressionCalculatorTest
   [INFO] 
   [INFO] Results:
   [INFO] 
   [INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
   ```
3. 编译与运行：
   ```bash
   mkdir -p out
   javac -d out $(find src/main/java -name "*.java")
   java -cp out com.lichen.calculator.App input.txt output-new.txt
   ```
   运行成功后可对比 `output-new.txt` 与 `output.txt`，内容相同。
3. 若需指定自定义文件：
   ```bash
   java -cp out com.lichen.calculator.App <输入文件路径> <输出文件路径>
   ```

