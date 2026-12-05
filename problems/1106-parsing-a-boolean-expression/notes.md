## The task

Evaluate a boolean expression in prefix form: `t`, `f`, `!(e)`, `&(e₁,e₂,…)`, `|(e₁,e₂,…)`.

## Background

**Prefix notation with explicit parentheses has no precedence problem**: every operator comes with the
exact list of its operands. Two standard evaluators.

**Stack.** Push everything except commas. A closing parenthesis means the innermost operator is complete:
pop the values down to its `(`, pop the `(`, pop the operator, compute, and push the result as `t` / `f`.
For `&` and `|` only two facts about the operands matter: *was there a true?* and *was there a false?*

```text
&  → no operand is false          |  → some operand is true          !  → its operand is false
```

**Recursive descent.** The grammar is one rule: an expression is a literal, or an operator followed by a
parenthesised, comma-separated list of expressions. A function `parse()` reads one expression starting at
the current position and returns its value, calling itself for the operands.

**A trap in the recursive version: do not short-circuit the parsing.** Writing
`result = result && parse()` skips the call once `result` is false, so the position is not advanced past
the remaining operands. Always parse every operand; combine afterwards.

**Depth.** Expressions can be 2 · 10⁴ characters long and deeply nested; the stack version has no recursion
limit.

**Family.** 150 (postfix), 224 / 227 / 772 (infix calculators), 394, 726, 736 (Lisp), 1096 (set
expressions), 439 (ternary expressions).

## Approaches

### 1. Stack: on ')' pop the operands back to '(', apply the operator found below, push the result

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: stack_evaluate -->

### 2. Recursive descent with short-circuit-free evaluation: an expression is a literal or op(expr, expr, ...)

**Complexity.** O(n) time, O(nesting depth) stack.

**Choose it when** the grammar should be visible in the code.

<!-- code: recursive_descent -->

## The general form

See [problem 1096](../1096-brace-expansion-ii/README.md): parsing nested expressions.

- 1106 Parsing A Boolean Expression (prefix operators).
- 150 Evaluate Reverse Polish Notation (postfix).
- 224 Basic Calculator, 772 Basic Calculator III (infix).
- 439 Ternary Expression Parser, 736 Parse Lisp Expression.

## Edge cases

- A bare literal.
- Operators with a single operand.
- Deep nesting.
- An `&` whose first operand is false (later operands must still be consumed).

## Related problems

- 150, 224 Basic Calculator, 394 Decode String, 1096.
