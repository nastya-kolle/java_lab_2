# ExpressionSolver

A Java class for parsing and evaluating mathematical expressions. Expressions are automatically converted to **Reverse Polish Notation (RPN)** before evaluation.

## Table of Contents

- [About](#about)
- [Features](#features)
- [Supported Syntax](#supported-syntax)
- [Requirements](#requirements)
- [Installation & Usage](#installation--usage)
- [Example](#example)
- [Error Handling](#error-handling)
- [Project Structure](#project-structure)
- [License](#license)

## About

`ExpressionSolver` parses a string containing a mathematical expression, converts it into Reverse Polish Notation, and evaluates the result. It supports numbers, variables, standard arithmetic operators, factorial, unary minus, common trigonometric/exponential/logarithmic functions, and parentheses.

## Features

- Support for variables, with values assigned via `setVariable()`
- Support for nested functions and complex, multi-operator expressions
- Automatic conversion of the input expression to RPN for correct evaluation order
- Error handling for division by zero, negative factorials, and unknown tokens

## Supported Syntax

| Category | Supported |
|---|---|
| Numbers & variables | `x`, `3.14`, custom variable names |
| Arithmetic operators | `+`, `-`, `*`, `/`, `^` |
| Factorial | `!` |
| Unary minus | `-x` |
| Functions | `sin`, `cos`, `tg`, `ctg`, `exp`, `log` |
| Grouping | `(`, `)` |

## Requirements

- JDK 17 or higher
- Maven 3.6+

## Installation & Usage

```bash
# Clone the repository
git clone https://github.com/nastya-kolle/java_lab_2.git
cd java_lab_2

# Build the project
mvn clean package

# Run (update the path to the main class if needed)
mvn exec:java
```

## Example

```java
ExpressionSolver solver = new ExpressionSolver("sin(x) + 2 * (3 - 1)^2");
solver.setVariable("x", 0.0);

double result = solver.evaluate();
System.out.println(result); // 8.0
```

## Error Handling

`ExpressionSolver` detects and reports common error conditions instead of failing silently:

- **Division by zero** — throws an error when a division operation would divide by zero
- **Negative factorial** — throws an error when `!` is applied to a negative number
- **Unknown tokens** — throws an error when the expression contains an unrecognized symbol, function, or variable

## Project Structure

```
java_lab_2/
├── src/            # source code
├── pom.xml         # Maven build configuration
└── README.md
```

## License

This project was created for educational purposes as part of a Java lab assignment.
