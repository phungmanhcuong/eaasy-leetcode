## The task

The array is sorted. Return the larger of (how many negative numbers) and (how many positive numbers); zero is neither.

## Background

**Two binary searches.** The negatives end where the first number `≥ 0` starts. The positives start at the first number
`≥ 1`. Zeros sit in between and count for neither.

## Approaches

### 1. The array is sorted: binary search where the non-negative numbers start and where the positive numbers start; compare the two counts

**Complexity.** O(log n).

<!-- code: two_boundaries -->

## The general form

*Counts in a sorted array: binary search the boundaries.*

- 2529 Maximum Count of Positive Integer and Negative Integer.
- 34 Find First and Last Position of Element in Sorted Array.

## Edge cases

- Only zeros (0).

## Related problems

- 34.
