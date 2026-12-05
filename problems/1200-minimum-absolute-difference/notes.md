## The task

Given distinct integers, return all pairs `[a, b]` (`a < b`) whose difference equals the **minimum absolute
difference** of any two elements, in ascending order.

## Background

**After sorting, the closest pair is adjacent.** If `x < y` are not neighbours in sorted order, some `z`
lies between them and `z − x < y − x`. So only the `n − 1` neighbouring pairs need to be examined instead
of all `n(n − 1)/2`.

**One or two passes.** Either compute the minimum gap first and then collect the pairs that attain it, or
do both in one scan, clearing the result whenever a smaller gap appears.

**Output order.** Scanning the sorted array left to right produces the pairs already in ascending order,
each with `a < b`.

**Sorting to make "closest" local** is a recurring idea: 539 (minimum time difference, on a circle), 164
(maximum gap, by buckets in O(n)), 2144, 1509, 532 (pairs with a given difference).

## Approaches

### 1. Sort; the minimum difference is between neighbours; collect every neighbouring pair that attains it

**Complexity.** O(n log n) time, O(n) space.

<!-- code: sort_and_scan -->

## The general form

*Closest values: sort and compare neighbours.*

- 1200 Minimum Absolute Difference.
- 539 Minimum Time Difference (circular).
- 164 Maximum Gap (largest neighbour gap in linear time).
- 530 Minimum Absolute Difference in BST (inorder gives the sorted order).
- 2016 Maximum Difference Between Increasing Elements.

## Edge cases

- Two elements (one pair).
- Many pairs with the same minimum gap.
- Negative numbers.

## Related problems

- 539, 530, 164 Maximum Gap.
