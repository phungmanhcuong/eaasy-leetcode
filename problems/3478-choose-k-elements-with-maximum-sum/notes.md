## The task

For each index `i`, look at the indexes `j` with `nums1[j] < nums1[i]`. Pick at most `k` of them with the largest `nums2[j]` values and return
their sum.

## Background

**Sort by `nums1`.** Then the allowed `j`s for an index are everything earlier in sorted order with a strictly smaller value.

**Keep the best `k` so far.** A min-heap of size `k` holds the `k` largest `nums2` values seen, plus their sum. When the heap grows past `k`,
drop its smallest.

**Equal values.** Indexes with the same `nums1` value must not count each other, so answer the whole group first, then add it to the heap.

## Approaches

### 1. Sort the indexes by nums1; walk them in that order, answering a whole group of equal nums1 values before adding the group; a min-heap keeps the k largest nums2 values seen so far and their sum

**Complexity.** O(n log n).

<!-- code: sorted_with_heap -->

## The general form

*"Best k among the items smaller than me": sort, then keep a size-k heap while walking.*

- 3478 Choose K Elements With Maximum Sum.
- 1383 Maximum Performance of a Team.

## Edge cases

- All `nums1` values equal (every answer is 0).

## Related problems

- 1383.
