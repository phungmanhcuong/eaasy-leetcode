## The task

Return the maximum average of a contiguous subarray of **exactly `k`** elements.

## Background

**The fixed-size sliding window** in its simplest form. Because `k` is fixed, the largest average belongs to
the largest **sum**: maximise the sum and divide once at the end.

Moving a window one step to the right changes its sum by exactly two elements:

```text
sum(next window) = sum(current window) + nums[i] − nums[i − k]
```

So after computing the first window in O(k), every further window costs O(1): **O(n) in total** instead of
O(n·k) for summing each window from scratch.

**Details.**

- Initialise the best with the **first window's sum**, not with 0: all windows may be negative.
- Keep sums as integers and divide once; averaging inside the loop introduces rounding and is slower.
- With `n` up to 10⁵ and values up to 10⁴ the sum fits in 32 bits here; a `long` costs nothing.

**Prefix sums** give the same window sums as differences (`prefix[end] − prefix[end − k]`) and are the tool
when windows of **many different sizes** are queried; for a single fixed size the running sum needs no extra
memory.

This skeleton (build the first window, then slide: add one, remove one, update the answer) underlies 438 / 567
(letter counts), 1456 (vowels), 2090 (k-radius averages), 1343, and with a variable size 209, 3, 76.

## Approaches

### 1. Slide a window of size k, adding the entering element and removing the leaving one

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: sliding_sum -->

### 2. Prefix sums; every window sum is a difference

**Complexity.** O(n) time and space.

**Choose it when** several window sizes are needed.

<!-- code: prefix_sums -->

## The general form

*A statistic of every window of fixed size k, updated in O(1) per step:*

| Problem | What is maintained |
|---|---|
| 643 Maximum Average Subarray I | the sum |
| 1456 Maximum Number of Vowels in a Substring of Given Length | a count |
| 438 / 567 anagram windows | letter counts and a mismatch counter |
| 239 Sliding Window Maximum | a monotonic deque (the max is not invertible) |
| 480 Sliding Window Median | two heaps or a sorted container |
| 644 Maximum Average Subarray II (length ≥ k) | binary search on the average + prefix minima |

## Edge cases

- `k = 1` (the maximum element) and `k = n` (the whole array).
- All values negative.
- The best window at either end.

## Related problems

- 1456, 2090 K Radius Subarray Averages, 209 Minimum Size Subarray Sum, 239 Sliding Window Maximum.
