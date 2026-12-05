## The task

Count the pairs `i < j` with `lower ≤ nums[i] + nums[j] ≤ upper`.

## Background

**The order of the numbers does not matter** for which pairs qualify (a pair is just two numbers), so sort.

**"Between" = "at most upper" minus "at most lower − 1".** Counting pairs with a sum at most some limit is a two-pointer
walk on the sorted array: if `a[i] + a[j]` fits, then so does `a[i]` with every number between them.

## Approaches

### 1. Sort; count pairs with sum at most upper and subtract the pairs with sum at most lower - 1; each count uses two pointers from both ends

**Complexity.** O(n log n).

<!-- code: at_most_twice -->

## The general form

*Count pairs with a sum in a range: (at most high) − (at most low − 1), each with two pointers.*

- 2563 Count the Number of Fair Pairs.
- 1679 Max Number of K-Sum Pairs.

## Edge cases

- Negative numbers.
- Large counts (64 bits).

## Related problems

- 1679.
