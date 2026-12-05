## The task

Choose a non-empty subsequence of `nums` such that any two chosen neighbours are at most `k` positions apart.
Return the largest possible sum.

## Background

**DP on the last chosen element.** Let `best[i]` be the best sum of a valid subsequence that ends at `i`. The
element chosen before `i` is one of the previous `k` positions, or there is none:

```text
best[i] = nums[i] + max(0, best[i−k], …, best[i−1])
```

**The maximum over a sliding window.** Computing it naively costs O(k) per step. A **monotonic deque**
(as in [problem 239](../0239-sliding-window-maximum/README.md)) keeps the indexes of the window with
decreasing `best` values, so the front is always the maximum: O(1) per step on average, O(n) in total.

**Related "DP + sliding window max" problems:** 1696 (jump game VI: the same structure without the "start
fresh" option), 239, 862.

## Approaches

### 1. best[i] = nums[i] + max(0, best of the previous k positions); a decreasing deque gives that maximum in O(1)

**Complexity.** O(n) time, O(k) space for the deque.

<!-- code: deque_max_dp -->

## The general form

*DP whose step takes the maximum of the last k values: a monotonic deque.*

- 1425 Constrained Subsequence Sum.
- 1696 Jump Game VI.
- 239 Sliding Window Maximum.

## Edge cases

- All negative (the single largest element).
- `k = 1` (a contiguous run).
- A long bad stretch that can be jumped over.

## Related problems

- 1696, 239.
