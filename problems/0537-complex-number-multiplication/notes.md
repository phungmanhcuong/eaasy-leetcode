## The task

Two complex numbers are given as strings `"a+bi"` (integers `a`, `b`, possibly negative: `"1+-1i"`). Return
their product in the same format.

## Background

**The arithmetic.** Multiply out and use `i² = −1`:

```text
(a + bi)(c + di) = ac + ad·i + bc·i + bd·i²  =  (ac − bd) + (ad + bc)·i
```

**The parsing.** The format always has the shape *integer*, `+`, *integer*, `i`. A negative part keeps its own
minus sign **after** the separator (`"1+-1i"`), so the `+` is always the separator and there is exactly one:
split there, and drop the final `i`. Splitting on `-` or scanning for "the sign" would be wrong.

In Java `split("+")` needs escaping (`"\\+"`), since the argument is a regular expression; `indexOf('+')` avoids
the issue.

**The output** follows the same rule: always write `+` between the parts and let a negative imaginary part print
its own minus: `"0+-2i"`.

Magnitudes are at most 100, so products fit comfortably in an `int`.

The problem is a small instance of *parse a fixed textual format into numbers, compute, format back*; the same
care with signs and separators is needed in 592 (fractions) and 640 (linear equations).

## Approaches

### 1. Parse real and imaginary parts, apply (a + bi)(c + di) = (ac - bd) + (ad + bc)i

**Complexity.** O(length of the strings).

<!-- code: parse_and_multiply -->

## The general form

*Parse → compute → format:*

- 537 Complex Number Multiplication.
- 592 Fraction Addition and Subtraction (signed fractions, gcd to reduce).
- 640 Solve the Equation (collect coefficients on both sides).
- 43 Multiply Strings, 415 Add Strings (numbers too large to parse).
- 150 Evaluate Reverse Polish Notation, 227 Basic Calculator II (expressions).

## Edge cases

- Negative real or imaginary parts in the input.
- A result with a negative imaginary part (`+-`).
- Zero parts (`"0+0i"`).

## Related problems

- 592 Fraction Addition and Subtraction, 640 Solve the Equation, 43 Multiply Strings, 8 String to Integer (atoi).
