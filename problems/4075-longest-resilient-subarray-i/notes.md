## The task

A subarray is *resilient* if removing any one of its elements leaves a sum divisible by `k`. Return the length of the longest resilient subarray.

## Background

**What the rule means.** Removing `x` leaves `S − x`, which must be a multiple of `k`. So every element has the same remainder as the whole sum `S`
(mod `k`).

**Small input.** With at most 2500 numbers, grow subarrays from each start while every element has the same remainder `r`, and check whether the
running sum also has remainder `r`.

## Approaches

### 1. Removing any one element leaves a multiple of k exactly when every element has the same remainder r as the whole sum; grow subarrays from each start while the remainders stay equal, and check that the sum has remainder r too

**Complexity.** O(n²).

<!-- code: grow_and_check -->

## The general form

*"After removing any one element, P holds": turn it into a rule every element must satisfy.*

- 4075 Longest Resilient Subarray I.
- 4076 Longest Resilient Subarray II.

## Edge cases

- `k = 1` (everything is divisible).

## Related problems

- 4076.
