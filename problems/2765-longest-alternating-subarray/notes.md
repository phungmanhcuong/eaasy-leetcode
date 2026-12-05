## The task

An *alternating* subarray has length at least 2 and goes up by 1, down by 1, up by 1, and so on (like `3, 4, 3, 4`). Return
the longest length, or −1.

## Background

**Try every start** (`n ≤ 100`). From each start, extend while the differences follow `+1, −1, +1, …`.

## Approaches

### 1. Try each start; extend while the steps go +1, -1, +1, ...; keep the longest run of length at least 2

**Complexity.** O(n²).

<!-- code: try_each_start -->

## The general form

*Longest run with a step pattern: extend from each start (or reset in one pass).*

- 2765 Longest Alternating Subarray.
- 2760 Longest Even Odd Subarray With Threshold.

## Edge cases

- No pair goes up by exactly 1 (−1).

## Related problems

- 2760.
