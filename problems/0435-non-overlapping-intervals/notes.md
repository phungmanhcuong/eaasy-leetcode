## The task

Given intervals `[start, end]`, return the minimum number of intervals to remove so that the rest do not
overlap. Intervals that only touch at an endpoint (`[1, 2]` and `[2, 3]`) do not overlap.

## Background

**Flip the question.** Removing the fewest is keeping the most: find the **largest set of pairwise
non-overlapping intervals** (the classic *interval scheduling* or *activity selection* problem) and subtract
from `n`.

**The greedy rule: always keep the interval that ends first.** Sort by **end**. Scan; keep an interval if it
starts at or after the end of the last kept one.

*Why the earliest end is the right choice (exchange argument).* Take any optimal selection and look at its
first interval. Replace it with the interval that ends earliest overall: that one ends no later, so it cannot
collide with the rest of the selection. The selection stays valid and equally large. Hence some optimal
solution starts with the earliest-ending interval, and the argument repeats on what remains.

**The tempting wrong rules.**

- *Earliest start:* a long interval that starts first can block many short ones
  (`[1, 10], [2, 3], [4, 5], [6, 7]`).
- *Shortest first:* a short interval sitting across the boundary of two long ones can eliminate both.
- *Fewest conflicts:* fails on more elaborate examples.

Only "earliest end" leaves the maximum room for everything that follows.

**The DP view.** Sorted by start, the largest valid selection is a longest chain where each interval begins
after the previous one ends: the LIS-style O(n²) recurrence. It confirms the greedy and is the method that
survives when intervals have **weights** (problem 1235, where greedy fails and DP + binary search is needed).

## Approaches

### 1. Sort by end; keep every interval that starts after the last kept one ends

**Complexity.** O(n log n) time for the sort; O(1) extra.

**Choose it when** asked this question; state the exchange argument.

<!-- code: greedy_earliest_end -->

### 2. Sort by start; longest chain of non-overlapping intervals by DP

**Complexity.** O(n²): too slow for n = 10⁵ (marked slow); the reference for the tests.

<!-- code: dp_longest_chain -->

## The general form

*Interval problems solved by sorting on one endpoint and scanning:*

| Problem | Sort by | Rule |
|---|---|---|
| 435 Non-overlapping Intervals, 646 Maximum Length of Pair Chain | end | keep if start ≥ last end |
| 452 Minimum Number of Arrows to Burst Balloons | end | new arrow if start > last arrow position |
| 56 Merge Intervals | start | extend the current block while overlapping |
| 253 Meeting Rooms II | start, with a heap of ends | rooms in use at once |
| 1235 Maximum Profit in Job Scheduling | end | weighted: DP + binary search |
| 1288 Remove Covered Intervals | start asc, end desc | track the largest end |

## Edge cases

- Intervals that touch at an endpoint (kept together).
- Identical intervals (all but one removed).
- One interval covering all others.
- Negative coordinates; unsorted input.

## Related problems

- 452 Minimum Number of Arrows to Burst Balloons, 56 Merge Intervals, 646 Maximum Length of Pair Chain, 1235.
