## The task

Evaluate a string with non-negative integers and the operators `+ - * /` (no parentheses). Multiplication and
division bind tighter than addition and subtraction; division truncates towards zero.

## Background

**Precedence means: an expression is a sum of terms, and a term is a product.**

```text
3 + 2 * 2 - 8 / 3        =  (3)  +  (2 * 2)  −  (8 / 3)
```

`+` and `−` separate terms; `*` and `/` extend the current term. So while scanning left to right it is enough to
remember **the last term**: an addition or subtraction closes it (it can be added to the total), a
multiplication or division modifies it in place.

**The operator belongs to the number after it.** A number is known to be complete only when the *next* operator
(or the end) is seen. So keep the operator that *preceded* the number being read, and apply it at that moment:

```text
previous op '+':  total += term;  term = +number
previous op '-':  total += term;  term = −number
previous op '*':  term *= number
previous op '/':  term /= number
```

Starting with `op = '+'` treats the first number like any other; appending a final `+` flushes the last number
without code after the loop (a sentinel).

**With a stack** the same thing is said differently: push `+number` or `−number` as new terms; for `*` and `/`
pop the last term, combine, push back; at the end add everything up. Because a combination only ever touches the
top, the stack can be replaced by the single variable `term`: recognising that **only the top is ever used** is
what turns an O(n) stack into O(1) state.

**Division.** "Truncate towards zero" matters because terms can be negative (`1 − 7/2`: the term is `−7`, and
`−7 / 2` must be `−3`). Java's integer division truncates. Python's `//` floors; `int(a / b)` truncates and is
exact here because all intermediate values are far below 2⁵³.

## Approaches

### 1. One pass keeping the last term, no stack

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: last_term -->

### 2. Stack of terms: `*` and `/` combine with the top

**Complexity.** O(n) time, O(n) space.

**Choose it when** you are heading for problem 772 (with parentheses), where a stack of frames is needed anyway.

<!-- code: stack_of_terms -->

## The general form

See the calculator table in [problem 224](../0224-basic-calculator/README.md). Handling precedence in one pass:

- two levels (`+ −` below `* /`): the last-term trick (this problem);
- many levels or parentheses: an operator stack ordered by precedence (shunting-yard), or recursive descent with
  one function per level;
- 282 Expression Add Operators: the last-term trick inside a backtracking search (the "undo" of the last term
  when a `*` follows);
- 241 Different Ways to Add Parentheses: all groupings, by splitting at each operator.

## Edge cases

- A single number; spaces anywhere.
- `−` followed by `*` or `/` (the term is negative).
- Division with a negative term (truncation).
- Chains of `*` and `/` (left to right).

## Related problems

- 224 Basic Calculator, 772 Basic Calculator III, 150 Evaluate Reverse Polish Notation, 282 Expression Add
  Operators.
