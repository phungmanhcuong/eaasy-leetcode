## The task

Given a string of digits and a target, insert the operators `+`, `-` and `*` between digits (or nothing, which
joins digits into a longer number) so that the expression evaluates to the target. Return all such expressions.
Operands may not have leading zeros.

## Background

**The search space.** Between any two neighbouring digits there are four choices: `+`, `-`, `*`, or "no
operator". For `n` digits that is `4^(n−1)` expressions (n ≤ 10: at most 262 144). A backtracking search walks
them: *choose the next operand* (one or more digits) *and the operator in front of it*.

**The real difficulty: evaluating while building.** Evaluating each finished expression from scratch would cost
another factor n. The value must be maintained **incrementally**, and multiplication's higher precedence gets in
the way: after `2 + 3`, appending `* 4` does not multiply the running value 5; it changes the last term from 3
to 12.

**The last-term trick** (from problem 227). Carry two numbers down the recursion:

- `value`: the value of the expression so far;
- `last`: its last term, with sign (the part a following `*` would attach to).

```text
append  + x :   value + x,                    last = +x
append  − x :   value − x,                    last = −x
append  * x :   value − last + last·x,        last = last·x          (undo the last term, redo it multiplied)
```

`2 + 3 * 4`: after `2 + 3`, `value = 5, last = 3`; then `5 − 3 + 3·4 = 14`, `last = 12`. A chain `2 + 3 * 4 * 5`
keeps working because `last` is updated to the whole product.

**Rules that are easy to miss.**

- **Leading zeros.** `"05"` is not an operand: when the operand starts with `0`, only the single digit `0` is
  allowed. One `break` in the loop over operand lengths handles it.
- **The first operand** has no operator in front; it initialises both `value` and `last`.
- **Overflow.** Operands and products exceed 32 bits (`"2147483648"`, and products of five-digit pieces): use
  64-bit arithmetic in Java.
- **No pruning by magnitude.** With `*` and `−` (and zeros) a value far from the target can still come back, so
  there is no safe early cut-off.

## Approaches

### 1. Backtracking over cut points and operators, carrying the value and the last term

**Complexity.** O(4ⁿ) expressions, each of length O(n) when recorded. Extra space O(n).

<!-- code: backtracking_last_term -->

## The general form

*Enumerate expressions over a fixed sequence of operands and evaluate them incrementally:*

- 282 Expression Add Operators: operators and operand boundaries unknown.
- 241 Different Ways to Add Parentheses: operators fixed, grouping unknown (split recursion).
- 494 Target Sum: only `+` and `−` in front of fixed numbers: no need to enumerate, a subset-sum DP counts the
  ways.
- 679 24 Game: any order, any grouping, four operators: pick two numbers, combine, recurse.
- 227 / 224 calculators: one given expression, the same last-term idea.

## Edge cases

- Operands with a leading zero (only the single digit 0 is allowed).
- The whole string as one operand.
- Values beyond 32 bits during the computation.
- Multiplication directly after a subtraction (`1-2*3`).

## Related problems

- 227 Basic Calculator II, 241 Different Ways to Add Parentheses, 494 Target Sum, 679 24 Game.
