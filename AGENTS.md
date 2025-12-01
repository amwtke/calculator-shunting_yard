# Repository Guidelines

## Project Structure & Module Organization
- Java 17 Maven project. CLI entry `src/main/java/com/lichen/calculator/App.java` reads an input file line-by-line, writes results, and keeps a previous copy as `output.prev.txt`.
- Expression pipeline lives in `src/main/java/com/lichen/calculator/core`: `lexer` (tokenize), `parser` (Shunting Yard to RPN), `engine` (RPN evaluator), `operator` (extensible operators), `model` (tokens/types).
- Tests reside in `src/test/java/com/lichen/calculator` with end-to-end I/O coverage (`AppTest`) and calculator logic coverage (`ExpressionCalculatorTest`).
- Sample files `input.txt`, `output.txt`, and `output-new.txt` demonstrate expected I/O. Build artifacts land in `target/`; ad-hoc compiled classes may go to `out/`.

## Build, Test, and Development Commands
- `mvn clean test` — compile and run all JUnit 5 tests via Surefire.
- `mvn clean package` — produce the jar in `target/`; run via `java -cp target/calculator-demo-1.0.0.jar com.lichen.calculator.App input.txt output.txt`.
- `mvn compile` then `java -cp target/classes com.lichen.calculator.App <in> <out>` for quick local runs; args are optional and default to `input.txt` / `output.txt`.
- Rapid edit loop without Maven: `mkdir -p out && javac -d out $(find src/main/java -name "*.java")` then `java -cp out com.lichen.calculator.App`.

## Coding Style & Naming Conventions
- Follow existing tab-based indentation and brace placement; keep lines readable under ~120 chars.
- Use `BigDecimal` for arithmetic; avoid implicit double math. Normalize output via `stripTrailingZeros()` and `toPlainString()` when needed.
- Public methods and non-trivial logic favor Javadoc with concise descriptions; keep comments purposeful.
- Naming: packages lowercase; classes/interfaces PascalCase; methods/fields camelCase; constants UPPER_SNAKE. Tests end with `*Test`.

## Testing Guidelines
- JUnit 5 is the standard; extend existing patterns (`assertEquals`, `assertThrows`) to cover new operators, unary cases, and error paths.
- For file I/O behavior, mirror `AppTest`: use temp files and verify exact output lines (including error messages like `Error:不能除0` and `Error:语法错误！`).
- Add tests whenever changing tokenization rules, operator precedence, or formatting to prevent regressions in Shunting Yard and RPN evaluation.

## Commit & Pull Request Guidelines
- Repository history uses short, single-line subjects (e.g., `gitignore`, `first`). Prefer imperative mood and keep subjects under ~60 chars.
- PRs should include: scope summary, notable behavior changes (e.g., new operator, altered I/O defaults), sample input/output demonstrating the change, and a note on tests run (`mvn test` at minimum).
- If adding operators, describe how `IOperator.fromChar` was extended and update any relevant examples or docs.
