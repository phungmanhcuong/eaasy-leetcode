## The task

Return the largest `k` such that two subarrays of length `k`, right next to each other, are both strictly increasing.

## Background

**The same runs as [problem 3349](../3349-adjacent-increasing-subarrays-detection-i/README.md).** For one run of length `L`, `k = L / 2` fits.
For two touching runs `A` and `B`, `k = min(A, B)` fits. Take the best.

## Approaches

### 1. Same runs as 3349; the best k is the larger of half of one run, and the smaller of two touching runs

**Complexity.** O(n).

<!-- code: best_k -->

## The general form

See [problem 3349](../3349-adjacent-increasing-subarrays-detection-i/README.md).

- 3350 Adjacent Increasing Subarrays Detection II.
- 3349 Adjacent Increasing Subarrays Detection I.

## Edge cases

- Two numbers (k = 1).

## Related problems

- 3349.
