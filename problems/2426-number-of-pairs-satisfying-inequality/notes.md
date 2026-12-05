## The task

Count the pairs `i < j` with `nums1[i] − nums1[j] ≤ nums2[i] − nums2[j] + diff`.

## Background

**Rewrite the condition.** Move terms around: `nums1[i] − nums2[i] ≤ nums1[j] − nums2[j] + diff`. With
`d[k] = nums1[k] − nums2[k]`, that is just `d[i] ≤ d[j] + diff`.

**Count earlier values below a limit.** Go through `j` from left to right. For each, count how many earlier `d[i]` are at
most `d[j] + diff`, then add `d[j]`. A Fenwick tree over the sorted values does both steps in O(log n), as in
[problem 315](../0315-count-of-smaller-numbers-after-self/README.md).

## Approaches

### 1. Rewrite the condition as d[i] <= d[j] + diff with d = nums1 - nums2; walk j from left to right and count earlier d[i] values up to d[j] + diff with a Fenwick tree over the sorted values

**Complexity.** O(n log n).

<!-- code: difference_and_bit -->

## The general form

See [problem 315](../0315-count-of-smaller-numbers-after-self/README.md): move terms so each side depends on one index,
then count with a Fenwick tree.

- 2426 Number of Pairs Satisfying Inequality.
- 315 Count of Smaller Numbers After Self.
- 493 Reverse Pairs.

## Edge cases

- Negative `diff`.
- Many equal values.

## Related problems

- 315, 493.
