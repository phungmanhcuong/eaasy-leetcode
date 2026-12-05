## The task

For each query `q`, return how many +1 / −1 steps it takes to make every number equal to `q`. That is `Σ |nums[i] − q|`.

## Background

**Split the numbers at `q`.** After sorting, the numbers below `q` form a prefix and the rest a suffix.

- Numbers below `q` need `q · count − their sum` steps.
- Numbers above need `their sum − q · count` steps.

Prefix sums give both sums at once, and binary search finds the split.

## Approaches

### 1. Sort and build prefix sums; for each query q, the numbers below q cost q * count - their sum, the numbers above cost their sum - q * count; binary search where they split

**Complexity.** O((n + q) log n).

<!-- code: split_at_query -->

## The general form

See [problem 1685](../1685-sum-of-absolute-differences-in-a-sorted-array/README.md): sums of distances to a point:
sort, prefix sums, split at the point.

- 2602 Minimum Operations to Make All Array Elements Equal.
- 1685 Sum of Absolute Differences in a Sorted Array.

## Edge cases

- Totals above 32 bits.

## Related problems

- 1685.
