## The task

While the string of digits is longer than `k`: cut it into groups of `k` (the last may be shorter), replace each group by
the sum of its digits (written as a number), and join.

## Background

**Simulate the rounds.** Each round makes the string much shorter, so there are only a few rounds.

## Approaches

### 1. While the string is longer than k, cut it into groups of k, replace each group by its digit sum, and join

**Complexity.** O(n log n) at most.

<!-- code: repeat_rounds -->

## The general form

*Repeat a shrinking step until a condition holds.*

- 2243 Calculate Digit Sum of a String.
- 258 Add Digits.

## Edge cases

- Already short enough.
- Sums with several digits (like 10).

## Related problems

- 258.
