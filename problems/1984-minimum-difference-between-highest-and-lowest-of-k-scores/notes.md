## The task

Pick `k` scores so that the highest minus the lowest is as small as possible.

## Background

**The best group is `k` neighbours in sorted order.** Any other choice spans at least as wide a range. Slide a
window of `k` over the sorted scores.

## Approaches

### 1. Sort; the best k scores are k neighbours in sorted order; take the smallest last-minus-first over all windows

**Complexity.** O(n log n).

<!-- code: sorted_window -->

## The general form

*Tightest group of k: sort and slide a window.*

- 1984 Minimum Difference Between Highest and Lowest of K Scores.
- 1509 Minimum Difference Between Largest and Smallest Value in Three Moves.

## Edge cases

- `k = 1` (0).

## Related problems

- 1509.
