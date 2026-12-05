## The task

Among all subarrays of length exactly `k`, return the smallest number of inversions (pairs `i < j` with `nums[i] > nums[j]`).

## Background

**Slide the window and update the count.**

- A number leaving on the left removes one inversion for every number after it in the window that is smaller.
- A number entering on the right adds one inversion for every number in the window that is bigger.

Do the leaving first, then the entering, so the pair of those two numbers is never counted.

A Fenwick tree over value ranks counts "bigger" and "smaller" in O(log n).

## Approaches

### 1. Slide a window of length k; a Fenwick tree over value ranks holds the window; adding a number on the right adds the count of bigger numbers in the window, removing one on the left subtracts the count of smaller ones; keep the smallest total

**Complexity.** O(n log n).

<!-- code: window_inversions -->

## The general form

*Counts over a sliding window that depend on order: update only the pairs touching the number that enters or leaves, with a Fenwick tree.*

- 3768 Minimum Inversion Count in Subarrays of Fixed Length.
- 315 Count of Smaller Numbers After Self.

## Edge cases

- `k = 1` (0).
- Equal numbers (not inversions).

## Related problems

- 315.
