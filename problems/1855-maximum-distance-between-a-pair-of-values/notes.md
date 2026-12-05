## The task

Both arrays are non-increasing. A pair `(i, j)` is valid if `i ≤ j` and `nums1[i] ≤ nums2[j]`. Return the largest
`j − i` over valid pairs, or 0.

## Background

**Two pointers.** If `nums1[i] ≤ nums2[j]`, the pair works; try a bigger `j`. Otherwise `nums1[i]` is too big; move
to the next (smaller or equal) `nums1[i]`. Both pointers only move forward.

## Approaches

### 1. Both arrays are non-increasing; move j forward while nums2[j] is still at least nums1[i], otherwise move i; track the largest j - i

**Complexity.** O(m + n).

<!-- code: two_pointers -->

## The general form

*Pairs across two sorted arrays: two pointers moving one way.*

- 1855 Maximum Distance Between a Pair of Values.
- 88 Merge Sorted Array.

## Edge cases

- No valid pair (0).

## Related problems

- 88.
