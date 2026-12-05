## The task

Count the subarrays in which any two numbers differ by at most 2 (that is, max − min ≤ 2).

## Background

**Sliding window.** If a window is good, every smaller window inside it is good too. So for each right end, find the
furthest-left start that still gives a good window; all starts from there to the right end count.

**Fast max and min.** Two monotonic queues give the window's max and min at any moment. When the gap is above 2, move the left
end and drop indexes that fell out of the window.

## Approaches

### 1. Slide a window where max - min <= 2, keeping the max and min with two monotonic queues; every window ending at right adds right - left + 1 subarrays

**Complexity.** O(n).

<!-- code: window_deques -->

## The general form

*Count subarrays with max − min ≤ limit: sliding window with min and max queues.*

- 2762 Continuous Subarrays.
- 1438 Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit.

## Edge cases

- All numbers far apart (only single numbers count).

## Related problems

- 1438.
