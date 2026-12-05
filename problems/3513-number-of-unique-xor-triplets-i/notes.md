## The task

`nums` holds each number from 1 to `n` once. Count the different values of `nums[i] XOR nums[j] XOR nums[k]` with `i ≤ j ≤ k` (an index may be
used more than once).

## Background

**Small cases.** `n = 1`: only 1. `n = 2`: 1 and 2 (for example `1 ^ 1 ^ 2 = 2`, `1 ^ 1 ^ 1 = 1`), so 2 values.

**From `n = 3` on, every value below the next power of two is reachable.** Using an index twice cancels it, so any single number counts. XORs of
two or three numbers from `1..n` fill in the rest up to `2^bits(n) − 1`, and nothing can go above that, since no number has a higher bit.

## Approaches

### 1. With all of 1..n available (n >= 3), XORs of three of them reach every number below the next power of two above n; so the answer is that power of two (n = 1 gives 1, n = 2 gives 2)

**Complexity.** O(1).

<!-- code: power_of_two -->

## The general form

*XOR of numbers below `2^b` stays below `2^b`; with enough choices, everything there is reachable.*

- 3513 Number of Unique XOR Triplets I.
- 3514 Number of Unique XOR Triplets II.

## Edge cases

- `n = 1` and `n = 2`.

## Related problems

- 3514.
