## The task

Each job has a start time, an end time and a profit. Choose jobs that do not overlap (a job may start at the
exact time another ends) to maximise the total profit.

## Background

**Weighted interval scheduling.** Without weights, the greedy "earliest end first" is optimal (435). With
weights it is not: a DP is needed.

**Sort by end time.** Let `best[i]` be the most profit achievable with the first `i` jobs in that order.
The `i`-th job is either

- **skipped**: `best[i − 1]`;
- **taken**: its profit plus `best[k]`, where `k` is the number of jobs that end no later than it starts.
  Because the jobs are sorted by end, those form a prefix, and `k` is found by binary search.

```text
best[i] = max(best[i − 1], profit_i + best[k])
```

**Why sorting by end makes the "compatible jobs" a prefix.** Every job ending at or before `start_i` comes
earlier in the order; every job in that prefix is compatible with job `i`; and `best[k]` already considers
all subsets of them.

**Touching intervals.** "Ends at or before the start" uses `≤`: `bisect_right` / upper bound.

**Relatives.** 1751 (at most k events: add a count dimension), 2008 (taxi earnings), 2054 (two events), 1353
(unit-time events: greedy with a heap), 646.

## Approaches

### 1. Sort jobs by end time; best[i] = max(skip job i, its profit + best of the jobs ending by its start), found by binary search

**Complexity.** O(n log n) time, O(n) space.

<!-- code: dp_sorted_by_end -->

## The general form

*Weighted interval scheduling: sort by end, DP over prefixes, binary search for the last compatible job.*

- 1235 Maximum Profit in Job Scheduling.
- 1751 Maximum Number of Events That Can Be Attended II.
- 2008 Maximum Earnings From Taxi.
- 2054 Two Best Non-Overlapping Events.
- 435 Non-overlapping Intervals (unweighted: greedy).

## Edge cases

- Jobs that touch end-to-start (compatible).
- One long valuable job versus many short ones.
- Input not sorted.

## Related problems

- 1751, 2008, 435.
