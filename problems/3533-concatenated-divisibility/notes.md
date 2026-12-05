## The task

Order the numbers so that writing them one after another gives a number divisible by `k`. Return the smallest such order (compared as a list of
numbers), or an empty list.

## Background

**Only the remainder matters.** Appending a number `x` with `d` digits turns remainder `r` into `(r · 10^d + x) mod k`.

**Bitmask DP.** With at most 13 numbers, `can[mask][r]` tells whether the numbers not in `mask` can follow a prefix with remainder `r` and finish at
0.

**Smallest order.** Sort the numbers. Build the answer from the left: at each position take the smallest unused number that keeps `can` true.

## Approaches

### 1. can[mask][r] = whether the numbers not in mask can follow a prefix with remainder r and end at 0 mod k; then build the answer from the left, taking the smallest number that keeps it possible

**Complexity.** O(2ⁿ · k · n).

<!-- code: remainder_dp_then_greedy -->

## The general form

*Smallest order that meets a condition: a DP that says "still possible?", then a greedy pass that follows it.*

- 3533 Concatenated Divisibility.
- 1681 Minimum Incompatibility.

## Edge cases

- No order works (empty list).
- Numbers with different digit counts.

## Related problems

- 1681.
