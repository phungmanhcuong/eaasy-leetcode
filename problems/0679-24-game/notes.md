## The task

Four cards with values 1 … 9 are given. Using each card exactly once, the operators `+ − × ÷` (real division)
and parentheses, decide whether an expression equal to 24 can be formed. Cards cannot be concatenated and there
is no unary minus.

## Background

**Search over "combine two numbers".** Any expression has a last-evaluated innermost operation that combines
two of the current values into one. So: *pick two numbers from the list, replace them by the result of an
operation, and recurse on the shorter list*, until one number remains. This formulation covers **every
parenthesisation automatically**, including `(a ∘ b) ∘ (c ∘ d)`, without enumerating expression trees.

**Size of the search.** From 4 numbers: 6 pairs × 6 results (`a+b`, `a−b`, `b−a`, `a·b`, `a/b`, `b/a`), then
3 pairs × 6, then 1 pair × 6: `36 · 18 · 6 = 3888` leaves. Constant, tiny.

**Details.**

- Subtraction and division are not commutative: both orders are tried. Addition and multiplication need one.
- **Division by zero** must be skipped (intermediate results can be 0: `3 − 3`).
- **Real division produces fractions.** `8 / (3 − 8/3) = 24` passes through `1/3`. With floating point, the
  final comparison must use a tolerance (`|x − 24| < 10⁻⁶`); comparing with `==` fails on such cases.

**Exact arithmetic instead of a tolerance.** Represent every value as a fraction `p/q` of integers and apply
the school rules; the final test is `p == 24·q`. No rounding questions at all, and with four one-digit cards
the numbers stay small. The second approach does this; it also serves as the check of the tolerance-based one.

**Generalisation.** The same search solves "reach a target with these numbers" for any target and any small
count of numbers; with more numbers, memoising on the sorted multiset of values prunes repeated states.

## Approaches

### 1. Repeatedly replace two numbers by the result of an operation; compare with 24 within a tolerance

**Complexity.** Constant: a few thousand states.

**Choose it when** asked this question.

<!-- code: combine_pairs_float -->

### 2. The same search with exact fractions (numerator, denominator)

**Complexity.** The same.

**Choose it when** exactness is preferred over an epsilon.

<!-- code: combine_pairs_exact -->

## The general form

*Search over expressions by repeatedly combining two operands:*

- 679 24 Game (any pair, any operator).
- 282 Expression Add Operators (operators inserted between digits in fixed order, with precedence).
- 241 Different Ways to Add Parentheses (fixed order: split at each operator).
- 494 Target Sum (only + and −: becomes a subset-sum DP).
- 1896 Minimum Cost to Change the Final Value of Expression.

## Edge cases

- Solutions that need fractions (`3 3 8 8`, `1 5 5 5`, `1 3 4 6`).
- Intermediate zero (no division by it).
- Solutions of the form `(a ∘ b) ∘ (c ∘ d)`.
- Impossible hands (`1 1 1 1`, `9 9 9 9`).

## Related problems

- 282 Expression Add Operators, 241 Different Ways to Add Parentheses, 494 Target Sum.
