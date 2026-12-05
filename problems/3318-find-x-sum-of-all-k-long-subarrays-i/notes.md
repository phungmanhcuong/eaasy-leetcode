## The task

The *x-sum* of a window keeps only the `x` most frequent values (on ties, the bigger value wins) and adds up all their copies. Return the x-sum
of every window of length `k`.

## Background

**The array is small,** so recount each window. For big arrays, see
[problem 3321](../3321-find-x-sum-of-all-k-long-subarrays-ii/README.md).

## Approaches

### 1. For each window, count the values, keep the x values with the highest count (bigger value first on ties), and add up count times value for those

**Complexity.** O(n · k log k).

<!-- code: count_each_window -->

## The general form

*Small input: recompute each window.*

- 3318 Find X-Sum of All K-Long Subarrays I.
- 3321 Find X-Sum of All K-Long Subarrays II.

## Edge cases

- Fewer than `x` different values (everything counts).

## Related problems

- 3321.
