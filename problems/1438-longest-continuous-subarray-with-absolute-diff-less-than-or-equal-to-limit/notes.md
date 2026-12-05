## The task

Return the length of the longest subarray in which the difference between any two elements is at most
`limit` (that is, `max − min ≤ limit`).

## Background

**Sliding window.** If a window is fine, every smaller window inside it is fine too. So grow the window to the
right, and when it breaks the rule, shrink it from the left.

**We need the window's max and min quickly.** Keep two monotonic deques (as in
[problem 239](../0239-sliding-window-maximum/README.md)):

- a **decreasing** deque whose front is the current maximum;
- an **increasing** deque whose front is the current minimum.

When the left end moves past a value that is at the front of a deque, remove it from there. Each value enters
and leaves each deque once: O(n).

**Alternative:** a sorted multiset (Java `TreeMap` of counts) gives max and min in O(log n): O(n log n).

**Related:** 239, 1425, 2762 (continuous subarrays: the same window with limit 2).

## Approaches

### 1. Grow a window; a decreasing deque gives its maximum and an increasing deque gives its minimum; shrink from the left while max - min > limit

**Complexity.** O(n) time and space.

<!-- code: two_deques -->

## The general form

*Sliding window with a condition on its max and min: two monotonic deques.*

- 1438 Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit.
- 2762 Continuous Subarrays.
- 239 Sliding Window Maximum.

## Edge cases

- `limit = 0` (equal values only).
- Everything fits.
- Duplicate values at the window's front.

## Related problems

- 2762, 239.
