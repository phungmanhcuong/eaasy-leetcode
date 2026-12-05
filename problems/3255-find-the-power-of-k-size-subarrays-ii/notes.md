## The task

Same as [problem 3254](../3254-find-the-power-of-k-size-subarrays-i/README.md), with up to 10⁵ numbers.

## Background

**The same one-pass run length** is already O(n).

## Approaches

### 1. Same as 3254: keep the length of the +1 run ending at each index; a window qualifies when the run covers it

**Complexity.** O(n).

<!-- code: step_run -->

## The general form

See [problem 3254](../3254-find-the-power-of-k-size-subarrays-i/README.md).

- 3255 Find the Power of K-Size Subarrays II.
- 3254 Find the Power of K-Size Subarrays I.

## Edge cases

- `k = n` (one window).

## Related problems

- 3254.
