## The task

Same count as [problem 3699](../3699-number-of-zigzag-arrays-i/README.md), but `n` can be 10⁹ (with at most 75 values).

## Background

**The counts follow a fixed rule.** The DP of 3699 moves a vector of `2m` numbers forward with the same linear step each time. So the totals for
lengths 2, 3, 4, … satisfy a linear recurrence of order at most `2m`: each total is a fixed combination of the previous few.

**Find the rule.** Compute the first `4m + 10` totals with the 3699 DP. Berlekamp–Massey finds the shortest recurrence that produces them.

**Jump to `n`.** A term far ahead equals `x^k` reduced modulo the recurrence's polynomial, applied to the first terms. Raising `x` to the power `k`
by repeated squaring takes O(d² log n) for a rule of length `d`.

## Approaches

### 1. The counts for growing n follow a fixed linear rule (a linear recurrence of order at most 2m); compute the first few counts with the DP from part I, find the rule with Berlekamp-Massey, then jump to n by raising x to the power n modulo the rule's polynomial

**Complexity.** O(m² log n).

<!-- code: recurrence_jump -->

## The general form

*A linear DP with a huge number of steps: find the linear recurrence (Berlekamp–Massey) and jump with polynomial powers, or use matrix powers.*

- 3700 Number of ZigZag Arrays II.
- 1220 Count Vowels Permutation.

## Edge cases

- A single allowed value (0).

## Related problems

- 3699.
