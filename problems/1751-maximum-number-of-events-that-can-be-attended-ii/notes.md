## The task

Each event has a start day, an end day (both included) and a value. Attend at most `k` events, never two that
share a day. Return the largest total value.

## Background

**Sort by start, then decide for each event: skip it or take it.** If you take event `i`, the next event you can
attend is the first one that **starts after** event `i` ends. Binary search finds it.

```text
best(i, left) = max( best(i + 1, left),                       skip event i
                     value[i] + best(next[i], left − 1) )     take event i
```

**Size.** `n · k ≤ 10⁶` states, each O(1).

**Touching counts as overlapping.** An event ending on day 2 and one starting on day 2 share a day.

**Related:** 1235 (maximum profit in job scheduling: the same DP without a limit on the count), 1353, 2008.

## Approaches

### 1. Sort events by start; best(i, left) = max(skip event i, take it and jump to the first event that starts after it ends, with one fewer left); binary search finds that next event

**Complexity.** O(n · k + n log n) time, O(n · k) space.

<!-- code: dp_take_or_skip -->

## The general form

*Choose non-overlapping intervals for the most value: sort, then "skip or take and jump ahead" DP.*

- 1751 Maximum Number of Events That Can Be Attended II.
- 1235 Maximum Profit in Job Scheduling.
- 2008 Maximum Earnings From Taxi.

## Edge cases

- `k = 1` (the single most valuable event).
- Events sharing an end day and a start day (they overlap).

## Related problems

- 1235, 2008.
