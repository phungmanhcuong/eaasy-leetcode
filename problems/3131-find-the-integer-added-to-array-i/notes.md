## The task

Adding the same `x` to every number of `nums1` gives the same numbers as `nums2` (in some order). Find `x`.

## Background

**Compare the smallest numbers.** Adding `x` to everything also adds `x` to the smallest one.

## Approaches

### 1. Adding x to every number moves the smallest one by x too, so x = min(nums2) - min(nums1)

**Complexity.** O(n).

<!-- code: min_difference -->

## The general form

*A shift of everything: compare one fixed point, like the minimum.*

- 3131 Find the Integer Added to Array I.
- 3132 Find the Integer Added to Array II.

## Edge cases

- Negative `x`.

## Related problems

- 3132.
