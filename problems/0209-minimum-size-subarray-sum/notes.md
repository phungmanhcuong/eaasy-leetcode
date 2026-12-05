## The task

Given an array of **positive** integers and a target, return the length of the shortest contiguous subarray
whose sum is at least the target, or 0 if there is none. The follow-up asks for an O(n log n) solution after the
O(n) one.

## Background

**The "shortest valid window" template** of problem 76, in its simplest form: the window state is one number,
the sum.

```text
for right in range(n):
    add nums[right]
    while the window is valid (sum >= target):
        record its length
        remove nums[left]; left += 1
```

**Why it is correct: monotonicity from positivity.** All values are positive, so extending a window increases
its sum and shrinking decreases it. Two consequences:

- for a fixed right end, the valid left ends form a prefix `0 … L`, and the shortest valid window ends at the
  largest such `L`: shrink as far as validity allows;
- when the right end moves on, that `L` can only move further right. So `left` never needs to go back, and both
  pointers travel the array once: O(n).

**With negative numbers this breaks.** A longer window may have a smaller sum, the valid left ends are no longer
a prefix, and the window method gives wrong answers. That version (862 Shortest Subarray with Sum at Least K)
needs prefix sums with a monotonic deque. Always check *why* a window may shrink before using the template.

**The O(n log n) alternative.** With positive values the prefix sums are strictly increasing, i.e. sorted. A
window `start … end−1` has sum `prefix[end] − prefix[start]`; it is valid when `prefix[end] ≥ prefix[start] +
target`. For each start, the first such `end` is a lower bound (problem 34) in the prefix array. This approach
is the one that generalises to "queries on a fixed array" and to situations where the window idea is not
available but sortedness of prefixes is.

## Approaches

### 1. Sliding window: shrink while the sum is large enough

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: sliding_window -->

### 2. Prefix sums and a binary search per start

**Complexity.** Time O(n log n), space O(n).

**Choose it when** the follow-up is asked.

<!-- code: prefix_binary_search -->

## The general form

See the table in [problem 76](../0076-minimum-window-substring/README.md): *shortest window with "enough of
something"*. The sum-based members:

- 209 Minimum Size Subarray Sum (positive values, window).
- 862 Shortest Subarray with Sum at Least K (any values: monotonic deque over prefix sums).
- 713 Subarray Product Less Than K, 1004 Max Consecutive Ones III: longest / counted windows with the mirrored
  loop.
- 560 Subarray Sum Equals K: exact sums with any values: prefix sums in a hash map, no window.

## Edge cases

- No subarray reaches the target (return 0).
- A single element already reaches it.
- The whole array is needed.
- Several elements must be dropped from the left after one large value arrives.

## Related problems

- 76 Minimum Window Substring, 862 Shortest Subarray with Sum at Least K, 713 Subarray Product Less Than K,
  3 Longest Substring Without Repeating Characters.
