## The task

The numbers `nums[0] / nums[1] / … / nums[n−1]` are divided from left to right. You may add parentheses anywhere
to change the order of evaluation. Return, as a string without redundant parentheses, the expression with the
**maximum** value. All numbers are at least 2.

## Background

The general problem "best parenthesisation of an expression" is an interval DP (problem 241 enumerates all of
them). Here algebra gives the answer directly.

**Where can each number end up?** However the parentheses are placed, the result has the form

```text
(product of some of the numbers) / (product of the others)
```

- `nums[0]` is always in the **numerator** (nothing is in front of it to divide it into).
- `nums[1]` is always in the **denominator**: it is the first thing `nums[0]` (or a group starting with it) is
  divided by, whatever the bracketing.
- Every other number can be moved to the numerator.

Since all numbers are greater than 1, the value is largest when the denominator is as small as possible: just
`nums[1]`, with everything else on top. One pair of parentheses achieves it:

```text
a / (b / c / d / …)  =  a · c · d · … / b
```

Inside the parentheses the division runs left to right, `b` gets divided by all later numbers, and dividing `a`
by that small quotient multiplies them back.

**Formatting.** With one number there is no operator; with two, `a/b` needs no parentheses (they would be
redundant, which the statement forbids). From three numbers on, the pattern above.

**The lesson.** Before building a DP over all bracketings, ask what the brackets can actually change. Here the
structure of division pins down the roles of the first two numbers, and positivity (in fact > 1) decides the
rest. If numbers between 0 and 1 were allowed, the argument would fail and the DP would be needed.

## Approaches

### 1. Put everything after the first number into one pair of parentheses

**Complexity.** O(n) to build the string.

<!-- code: bracket_the_tail -->

## The general form

*Optimal parenthesisation:*

- 553 Optimal Division (algebra settles it).
- 241 Different Ways to Add Parentheses (enumerate all results by splitting at each operator).
- 1896 Minimum Cost to Change the Final Value of Expression, 2019 (DP over an expression tree).
- matrix-chain multiplication, 1039, 312 (interval DP: the split point is the last operation).
- 678 / 22 (which bracketings are valid at all).

## Edge cases

- One number (no operator).
- Two numbers (no parentheses).
- Three or more (exactly one pair of parentheses).

## Related problems

- 241 Different Ways to Add Parentheses, 224 Basic Calculator, 282 Expression Add Operators, 312 Burst Balloons.
