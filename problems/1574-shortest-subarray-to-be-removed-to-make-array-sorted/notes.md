## The task

Remove one subarray (possibly empty) so that what remains is sorted in non-decreasing order. Return the
length of the shortest such subarray.

## Background

**What stays is a sorted prefix plus a sorted suffix.** Removing one piece from the middle leaves the part
before it and the part after it. Both must be sorted on their own, and the last kept value of the prefix must
not be bigger than the first kept value of the suffix.

**Two pointers.**

1. Find the longest sorted suffix, starting at `right`.
2. One option: remove everything before it.
3. Walk the sorted prefix with `left`. For each `left`, move `right` forward until `arr[right] ≥ arr[left]`.
   Then removing `arr[left + 1 .. right − 1]` works. Since `arr[left]` only grows, `right` only moves forward.

**Related:** 581 (shortest unsorted continuous subarray), 2972.

## Approaches

### 1. Keep a sorted prefix and a sorted suffix; for each prefix end, move a pointer in the suffix to the first value that is not smaller, and remove what lies between

**Complexity.** O(n) time, O(1) space.

<!-- code: join_prefix_suffix -->

## The general form

*Remove one middle piece: what remains is a prefix and a suffix; join them with two pointers.*

- 1574 Shortest Subarray to be Removed to Make Array Sorted.
- 581 Shortest Unsorted Continuous Subarray.
- 2972 Count the Number of Incremovable Subarrays II.

## Edge cases

- Already sorted (0).
- Strictly decreasing (keep one element).

## Related problems

- 581, 2972.
