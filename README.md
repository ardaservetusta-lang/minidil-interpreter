# MiniDil Interpreter

A Java-based programming language project developed
as part of the Programming Languages course.

This project extends a course-provided interpreter
with Turkish programming syntax and additional
language features.

## Features

- Turkish keywords and variable names
- Lexical analysis and parsing
- Variable declarations and assignments
- Arithmetic and logical expressions
- Conditional statements
- While and for loops
- Abstract Syntax Tree (AST)
- Example programs and grammar documentation

## Technologies

- Java
- EBNF
- Recursive Descent Parsing
- Abstract Syntax Trees

## Example

```text
tanım toplam = 0;
tanım i = 1;

(i <= 5) doğruyken {
    toplam = toplam + i;
    i = i + 1;
}

yaz toplam;
```

Expected output: 15

## Running the Project

Using JDK 17 or later, open a terminal in the
repository root and run:

```bash
javac -encoding UTF-8 -d out edu/ceng/smplminidil/*.java
java -cp out edu.ceng.smplminidil.Main input-tr.min
```

## Files

- `edu/` - Java source code
- `grammar.md` - Language grammar
- `input-tr.min` - Test programs
- `ornek.min` - Example program

## Author

Arda Servet Usta

The original interpreter framework was provided
as part of the university course.
