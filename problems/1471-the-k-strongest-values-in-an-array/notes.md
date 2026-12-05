## The task

The median `m` is the middle value of the sorted array (the lower middle for even lengths). A value `x` is
stronger than `y` if it is farther from the median: `|x − m| > |y − m|`, or the same distance and `x > y`.
Return the `k` strongest values, in any order.

## Background

**After sorting, the strongest values are at the two ends.** Values far below the median are at the
left end and values far above are at the right end. So use two pointers: compare the left end and the right
end, take the stronger one, and move that pointer inward. Repeat `k` times.

**Ties:** the same distance means the larger value wins, which is the right end.

## Approaches

### 1. Sort, find the median, then take from both ends with two pointers: the end farther from the median is stronger

**Complexity.** O(n log n).

<!-- code: two_pointers_after_sort -->

## The general form

*Values ranked by distance from a centre: sort, then take from both ends.*

- 1471 The k Strongest Values in an Array.
- 658 Find K Closest Elements (the opposite: closest first).
- 977 Squares of a Sorted Array.

## Edge cases

- Ties in distance.
- Duplicate values.

## Related problems

- 658, 977.
