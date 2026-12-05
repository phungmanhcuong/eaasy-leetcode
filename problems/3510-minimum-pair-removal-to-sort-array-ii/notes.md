## The task

Same as [problem 3507](../3507-minimum-pair-removal-to-sort-array-i/README.md) (repeatedly merge the neighbour pair with the smallest sum,
leftmost on ties, until the array is sorted), with up to 10⁵ numbers.

## Background

**Three pieces make each step fast.**

- A linked list holds the current numbers, so merging two of them is O(1).
- A min-heap holds every neighbour pair by `(sum, left index)`. Original indexes keep their left-to-right order, so the smallest index is the
  leftmost pair. Merges make some entries out of date; skip those when they come out.
- A count of neighbour pairs that are out of order. A merge only changes the pairs touching the two merged numbers, so update the count around them.
  The array is sorted exactly when the count is 0.

## Approaches

### 1. Keep the numbers in a linked list, all neighbour sums in a min-heap (skipping old entries), and a count of neighbour pairs that are out of order; each merge only changes the pairs around it, so stop when the count reaches 0

**Complexity.** O(n log n).

<!-- code: list_heap_badcount -->

## The general form

*Repeated "merge the best neighbours": a linked list plus a heap with lazy deletion, and a counter for the stop condition.*

- 3510 Minimum Pair Removal to Sort Array II.
- 3507 Minimum Pair Removal to Sort Array I.

## Edge cases

- Negative numbers (sums can get smaller).
- Already sorted (0).

## Related problems

- 3507.
