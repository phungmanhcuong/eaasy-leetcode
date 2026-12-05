## The task

`arr` is sorted and has distinct positive numbers. Return the `k`-th positive number that is **not** in `arr`.

## Background

**How many numbers are missing before `arr[i]`?** If nothing were missing, `arr[i]` would be `i + 1`. So
`arr[i] − (i + 1)` numbers are missing before it. This count only grows, so binary search finds the first
index `lo` where it reaches `k`.

**The answer.** Exactly `lo` numbers of `arr` are smaller than the answer, so the answer is `k + lo`.

## Approaches

### 1. Before arr[i], arr[i] - (i + 1) positive numbers are missing; binary search the first index where that count reaches k

**Complexity.** O(log n).

<!-- code: search_missing_count -->

## The general form

*Count something that grows along a sorted array, then binary search on that count.*

- 1539 Kth Missing Positive Number.
- 1060 Missing Element in Sorted Array.

## Edge cases

- The answer before the first element.
- The answer after the last element.

## Related problems

- 1060.
