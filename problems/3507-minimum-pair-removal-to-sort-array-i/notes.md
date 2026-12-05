## The task

While the array is not sorted (non-decreasing), replace the neighbour pair with the smallest sum (the leftmost one on a tie) by its sum. Return how
many replacements happen.

## Background

**The steps are fixed.** There is no choice to make, so just follow the rule. With at most 50 numbers this is quick. For big arrays, see
[problem 3510](../3510-minimum-pair-removal-to-sort-array-ii/README.md).

## Approaches

### 1. While the array is not sorted, merge the leftmost neighbour pair with the smallest sum into one number and count the steps

**Complexity.** O(n²) per run (O(n³) worst case overall, tiny here).

<!-- code: merge_smallest_pair -->

## The general form

*A process with no choices: simulate it.*

- 3507 Minimum Pair Removal to Sort Array I.
- 3510 Minimum Pair Removal to Sort Array II.

## Edge cases

- Already sorted (0).

## Related problems

- 3510.
