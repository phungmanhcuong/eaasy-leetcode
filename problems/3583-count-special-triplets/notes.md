## The task

Count index triplets `i < j < k` with `nums[i] = nums[k] = 2 · nums[j]`, modulo 10⁹ + 7.

## Background

**Fix the middle.** For a middle index `j`, any copy of `2 · nums[j]` on the left can pair with any copy on the right. Keep value counts for the left
part and the right part while walking through the array.

## Approaches

### 1. Fix the middle index j; the triplets using it are (copies of 2 * nums[j] to the left) times (copies to the right); keep value counts for both sides while walking

**Complexity.** O(n).

<!-- code: count_both_sides -->

## The general form

*Count triplets with a rule tied to the middle: fix the middle, multiply left and right counts.*

- 3583 Count Special Triplets.
- 1395 Count Number of Teams.

## Edge cases

- Zeros (`2 · 0 = 0`).

## Related problems

- 1395.
