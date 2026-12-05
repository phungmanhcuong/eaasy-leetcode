## The task

For every subarray, count its different values. Sort all those counts. Return the median (the smaller middle one for an even number of
subarrays).

## Background

**Too many subarrays to list.** There are about n²/2 of them. Instead, binary search the answer.

**The key question:** how many subarrays have **at most** `d` different values? A sliding window answers it in O(n): for each right end,
shrink until the window has at most `d` values, then every start in the window works.

The median is the smallest `d` for which that count reaches half of all subarrays.

## Approaches

### 1. Binary search the median value d; count the subarrays with at most d different values with a sliding window; the median is the smallest d whose count reaches half of all subarrays

**Complexity.** O(n log n).

<!-- code: search_distinct -->

## The general form

*"k-th smallest value among all subarrays": binary search the value, count subarrays at or below it.*

- 3134 Find the Median of the Uniqueness Array.
- 992 Subarrays with K Different Integers.

## Edge cases

- All values equal (median 1).

## Related problems

- 992.
