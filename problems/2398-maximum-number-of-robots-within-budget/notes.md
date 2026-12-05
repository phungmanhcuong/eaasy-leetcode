## The task

Running `k` consecutive robots costs `max(chargeTimes) + k · sum(runningCosts)` over those robots. Return the most
consecutive robots you can run within `budget`.

## Background

**Wider windows cost more.** Adding a robot can only raise the max, the count and the sum. So use a sliding window: grow
it on the right, and shrink it on the left while it is over budget.

**The window's max charge time.** Keep a deque of indexes whose charge times go down, as in
[problem 239](../0239-sliding-window-maximum/README.md). Its front is the current max; drop the front when it leaves the
window.

## Approaches

### 1. The cost grows when a window gets wider, so slide a window: keep the sum of running costs and the largest charge time (a decreasing deque); shrink from the left while the cost is over budget

**Complexity.** O(n).

<!-- code: window_with_max_deque -->

## The general form

See [problem 239](../0239-sliding-window-maximum/README.md): sliding window plus a monotonic deque for the window's max.

- 2398 Maximum Number of Robots Within Budget.
- 239 Sliding Window Maximum.
- 1438 Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit.

## Edge cases

- Even one robot is too expensive (0).
- Large costs (64 bits).

## Related problems

- 239, 1438.
