## The task

Add up every positive `x` within `k` of `n` that has no 1-bit in common with `n`.

## Background

**Small range.** At most 201 numbers to try, so check each one.

## Approaches

### 1. Try every positive x from n - k to n + k and add those with no common bits with n

**Complexity.** O(k).

<!-- code: check_range -->

## The general form

*Small search space: check every candidate.*

- 3954 Sum of Compatible Numbers in Range I.
- 2595 Number of Even and Odd Bits.

## Edge cases

- `n − k ≤ 0` (start from 1).

## Related problems

- 2595.
