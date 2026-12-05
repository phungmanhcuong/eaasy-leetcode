## The task

For each inner index `i`, its beauty is 2 if `nums[i]` is bigger than everything to its left and smaller than
everything to its right; otherwise 1 if it is between its two neighbours; otherwise 0. Return the total beauty.

## Background

**Compare with the left maximum and the right minimum.** A running maximum from the left and a precomputed
minimum from the right make each check O(1).

## Approaches

### 1. Precompute the largest value to the left and the smallest to the right of each index; beauty 2 when it beats them all, otherwise 1 when it beats its two neighbours

**Complexity.** O(n).

<!-- code: left_max_right_min -->

## The general form

*"Bigger than everything before and smaller than everything after": prefix max and suffix min.*

- 2012 Sum of Beauty in the Array.
- 915 Partition Array into Disjoint Intervals.

## Edge cases

- Three numbers.

## Related problems

- 915.
