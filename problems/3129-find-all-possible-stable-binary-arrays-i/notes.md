## The task

Count the arrays with exactly `zero` 0s and `one` 1s where no run of equal numbers is longer than `limit`. Answer modulo 10⁹ + 7.

## Background

**Remember the last number.** `end0[i][j]` counts the good arrays with `i` zeros and `j` ones that end in 0; `end1` the ones ending in 1.

**Adding a 0.** Put a 0 after any good array with `i − 1` zeros. That is fine unless it creates `limit + 1` zeros in a row. Those bad cases
are exactly the arrays that ended with a 1 and then got `limit + 1` zeros, so subtract `end1[i − limit − 1][j]`. Adding a 1 works the same
way.

This is the same as [problem 3130](../3130-find-all-possible-stable-binary-arrays-ii/README.md), which allows bigger inputs; the same DP
is fast enough for both.

## Approaches

### 1. ways0[i][j] / ways1[i][j] = arrays with i zeros and j ones that end in 0 / 1; adding a 0 to anything works, except it must not make a run of limit + 1 zeros, which removes exactly the arrays that ended with a 1 followed by limit zeros

**Complexity.** O(zero · one).

<!-- code: ends_with_dp -->

## The general form

*Count sequences with "no run longer than L": DP on the last value, and subtract the cases that make a run of L + 1.*

- 3129 Find All Possible Stable Binary Arrays I.
- 3130 Find All Possible Stable Binary Arrays II.

## Edge cases

- `limit` bigger than both counts (every arrangement works).

## Related problems

- 3130.
