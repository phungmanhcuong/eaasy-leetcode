## The task

You may halve (rounding up) at most `op1` numbers, and subtract `k` from at most `op2` numbers (only if the number is at least `k`). Each
number gets each operation at most once. Return the smallest possible sum.

## Background

**Each number has four options:** nothing, halve, subtract, or both. For "both", try both orders and keep the better one.

**DP with two budgets.** `best[a][b]` is the smallest sum so far using `a` halvings and `b` subtractions. Going through the numbers one by one
fills the table. The numbers are at most 100 and the budgets at most 100, so the table is small.

## Approaches

### 1. best[a][b] = smallest sum so far using a halvings and b subtractions; each number can get nothing, a halving, a subtraction, or both (in the better order)

**Complexity.** O(n · op1 · op2).

<!-- code: two_budgets -->

## The general form

*Two limited kinds of operations: DP over (how many of each used so far).*

- 3366 Minimum Array Sum.
- 474 Ones and Zeroes.

## Edge cases

- A number below `k` (no subtraction).

## Related problems

- 474.
