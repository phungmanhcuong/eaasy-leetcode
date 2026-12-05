## The task

Solve a linear equation in `x` given as a string with `+`, `-`, integer coefficients and constants on both
sides of `=`. Return `"x=value"`, or `"No solution"`, or `"Infinite solutions"`.

## Background

**Reduce to `a·x = b`.** Each side is a sum of terms of two kinds: constants and multiples of `x`. Collect, for
each side, the total coefficient of `x` and the total constant; then

```text
(coefLeft − coefRight) · x = constRight − constLeft          a · x = b
```

| a | b | Answer |
|---|---|---|
| ≠ 0 | any | `x = b / a` (an integer by the problem's guarantee) |
| 0 | 0 | infinitely many solutions |
| 0 | ≠ 0 | no solution |

**Parsing a side: one term at a time.** A term is `[sign] [digits] [x]`:

- the sign is optional for the first term;
- **no digits before `x` means coefficient 1** (`x`, `-x`), but **`0x` means 0**: "no digits" and "the digits
  0" must be told apart, so remember whether any digit was read (comparing positions, or testing the matched
  text), not whether the number is 0. This is the classic bug: `0x=0` must be "Infinite solutions";
- numbers may have several digits.

A regular expression (`([+-]?)(\d*)(x?)`) can pick the terms out; a hand-written scanner with an index does the
same and shows the logic.

**The general lesson.** Parse into a small numeric model (here two integers per side), then decide with
arithmetic. Trying to manipulate the string (moving terms across `=` textually) leads to far more cases than
collecting coefficients.

## Approaches

### 1. Scan both sides collecting the coefficient of x and the constant; solve a * x = b

**Complexity.** O(n) time, O(1) space.

<!-- code: collect_coefficients -->

## The general form

See the parse-compute-format list in [problem 537](../0537-complex-number-multiplication/README.md).

- 640 Solve the Equation (linear terms).
- 592 Fraction Addition and Subtraction (signed fractions).
- 224 / 227 Basic Calculator (expressions with precedence and brackets).
- 770 Basic Calculator IV (polynomials in several variables: terms as maps).
- 8 String to Integer (atoi) (one signed number).

## Edge cases

- A bare `x` or `-x` (coefficient ±1).
- `0x` (coefficient 0).
- `x` only on the right side; constants only on one side.
- All `x` terms cancelling, with equal or different constants.
- Multi-digit numbers and coefficients.

## Related problems

- 592 Fraction Addition and Subtraction, 537 Complex Number Multiplication, 227 Basic Calculator II, 770.
