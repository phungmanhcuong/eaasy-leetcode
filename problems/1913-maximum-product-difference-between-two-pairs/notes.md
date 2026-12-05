## The task

Choose four different positions `w, x, y, z` to maximise `nums[w]·nums[x] − nums[y]·nums[z]`.

## Background

**All numbers are positive.** So the first product should use the two largest numbers and the second the two
smallest.

## Approaches

### 1. All numbers are positive, so use the two largest for the first product and the two smallest for the second

**Complexity.** O(n log n) (O(n) by tracking the top two and bottom two).

<!-- code: sort_ends -->

## The general form

*Best pair: the extremes.*

- 1913 Maximum Product Difference Between Two Pairs.
- 1464 Maximum Product of Two Elements in an Array.

## Edge cases

- Four numbers.

## Related problems

- 1464.
