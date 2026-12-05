## The task

Return the maximum sum of a non-empty subarray of a **circular** array (the end connects to the beginning; a
subarray may use each element at most once).

## Background

**Two shapes of subarray.** In a circular array the best subarray either

1. lies inside the array without wrapping: the ordinary maximum-subarray problem (53, Kadane); or
2. **wraps around**: a suffix followed by a prefix. What it leaves out is a contiguous **middle** piece.

For shape 2, `sum = total − (sum of the omitted middle piece)`, so the best wrapping subarray omits the
**minimum-sum** ordinary subarray:

```text
answer = max( maxSubarray,  total − minSubarray )
```

One pass computes both with two Kadane recurrences (`cur = max(cur + x, x)` and `cur = min(cur + x, x)`).

**The all-negative trap.** If every element is negative, the minimum subarray is the whole array and
`total − minSubarray = 0` would correspond to the **empty** subarray, which is not allowed. In that case
return the ordinary maximum (the largest element). Test `maxSubarray < 0`.

**The general tool for circular windows: double the array.** A circular subarray of length ≤ `n` is an
ordinary subarray of `nums + nums` of length ≤ `n`. With prefix sums, the best subarray ending at `j` is
`P[j] − min(P[i])` for `j − n ≤ i < j`: a **sliding-window minimum**, maintained with a monotonic deque
(239). O(n) as well, and it extends to variants where the complement trick does not apply (length bounds,
862-style constraints).

**Circular = "linear or complement".** The same case split solves 213 (house robber II: exclude the first or
the last house), 2134 (minimum swaps to group ones in a circle) and 1658-style "take from both ends = leave a
middle".

## Approaches

### 1. The best circular subarray is either an ordinary one or the total minus the smallest ordinary one

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: kadane_max_and_min -->

### 2. Prefix sums of the doubled array with a monotonic deque of the smallest prefixes in the last n positions

**Complexity.** O(n) time, O(n) space.

**Choose it when** the subarray length has further constraints.

<!-- code: prefix_sums_deque -->

## The general form

*Circular arrays: double the array, or treat the answer as "linear case or complement".*

- 918 Maximum Sum Circular Subarray.
- 53 Maximum Subarray (the linear base).
- 213 House Robber II, 503 Next Greater Element II.
- 1658 Minimum Operations to Reduce X to Zero (ends = total minus a middle window).
- 862 Shortest Subarray with Sum at Least K, 239 Sliding Window Maximum (the deque).

## Edge cases

- All numbers negative (the largest single element; not 0).
- All numbers positive (the whole array).
- The best subarray does not wrap.
- A single element.

## Related problems

- 53 Maximum Subarray, 213 House Robber II, 1658, 239 Sliding Window Maximum.
