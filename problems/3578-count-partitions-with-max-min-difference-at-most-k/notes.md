## The task

Split the array into consecutive pieces so that in each piece, the largest minus the smallest number is at most `k`. Count the ways, modulo 10⁹ + 7.

## Background

**DP over prefixes.** `ways[i]` is the number of ways to split the first `i` numbers. The last piece ends at `i − 1` and can start anywhere from some
leftmost index up to `i − 1`; add up `ways` for all those starts.

**The leftmost start only moves right.** As the end moves right, a piece can only get more spread out. Two monotonic deques give the current max and
min, and the start moves right while the piece is too spread out.

**Adding up fast.** Prefix sums of `ways` give each range sum in O(1).

## Approaches

### 1. ways[i] = number of ways to split the first i numbers; the last piece can start anywhere from the leftmost start that keeps max - min <= k; two monotonic deques track that leftmost start, and prefix sums of ways add up the choices

**Complexity.** O(n).

<!-- code: window_dp -->

## The general form

*Count splits where each piece must satisfy a window rule: DP + sliding window + prefix sums.*

- 3578 Count Partitions With Max-Min Difference at Most K.
- 1438 Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit.

## Edge cases

- `k = 0` (pieces of equal numbers only).
- Every split works (2^(n−1)).

## Related problems

- 1438.
