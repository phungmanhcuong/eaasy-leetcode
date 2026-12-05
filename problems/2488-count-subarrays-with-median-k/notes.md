## The task

The numbers are 1 to `n`, all different. Count the subarrays whose median is `k`. (For an even length, the median is the
lower of the two middle numbers.)

## Background

**The subarray must contain `k`.** Then `k` is the median exactly when the numbers bigger and smaller than `k` are balanced:

- odd length: as many bigger as smaller (balance 0);
- even length: one more bigger than smaller (balance 1).

Count bigger numbers as +1 and smaller as −1.

**Split at `k`.** A subarray is a left part ending just before `k` plus a right part starting at `k`. Count the balances of
all left parts in a map. For each right part with balance `b`, the left part needs balance `−b` or `1 − b`.

## Approaches

### 1. Count bigger as +1 and smaller as -1; a subarray containing k has median k when its balance is 0 (odd length) or 1 (even length); count the balances of all left extensions, then match each right extension

**Complexity.** O(n).

<!-- code: balance_counts -->

## The general form

*Subarrays containing a fixed point with a balance rule: count left balances, match right balances.*

- 2488 Count Subarrays With Median K.
- 525 Contiguous Array.

## Edge cases

- `k` at an end of the array.
- The subarray `[k]` alone.

## Related problems

- 525.
