## The task

The array is strictly increasing. Count the triplets `i < j < k` with `nums[j] − nums[i] = diff` and
`nums[k] − nums[j] = diff`.

## Background

**A triplet is decided by its first number** `x`: the others must be `x + diff` and `x + 2·diff`. With distinct values in
a set, check each `x` in O(1).

## Approaches

### 1. The numbers are increasing and distinct; for each x, check whether x + diff and x + 2 * diff are also in the set

**Complexity.** O(n).

<!-- code: set_lookup -->

## The general form

*Fixed-step patterns: fix the first item, look up the rest.*

- 2367 Number of Arithmetic Triplets.
- 1. Two Sum.

## Edge cases

- No triplets (0).

## Related problems

- 1.
