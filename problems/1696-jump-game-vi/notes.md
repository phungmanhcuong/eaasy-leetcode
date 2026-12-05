## The task

Start at index 0 and reach the last index. Each jump moves forward by 1 to `k` places. Your score is the sum
of the numbers you land on (start and end included). Return the best score.

## Background

**DP on the landing spot.** `best[i] = nums[i] + max(best[i−k], …, best[i−1])`.

**The maximum over the last `k` values comes from a monotonic deque**, as in
[problem 1425](../1425-constrained-subsequence-sum/README.md). The only difference: here you **must** land on
index 0 and the last index, so there is no "start fresh" option.

## Approaches

### 1. best[i] = nums[i] + the best of the previous k positions; a decreasing deque gives that maximum in O(1)

**Complexity.** O(n) time, O(k) space for the deque.

<!-- code: deque_max_dp -->

## The general form

See [problem 1425](../1425-constrained-subsequence-sum/README.md): DP whose step takes the maximum of the last
k values.

- 1696 Jump Game VI.
- 1425 Constrained Subsequence Sum.
- 239 Sliding Window Maximum.

## Edge cases

- One number.
- `k = 1` (every number counts).

## Related problems

- 1425, 239.
