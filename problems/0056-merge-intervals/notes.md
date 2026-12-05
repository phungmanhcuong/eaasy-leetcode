## The task

Given a list of closed intervals `[start, end]`, merge all that overlap (touching ends count as overlapping) and
return the resulting disjoint intervals.

## Background

**Sorting creates locality.** In an arbitrary order, any interval may overlap any other. After **sorting by
start**, an interval can only overlap the block that is currently open: every earlier block ended before the
current block started, and all later intervals start even later. So one pass with one "open block" suffices.

Two intervals `[a, b]` and `[c, d]` with `a ≤ c` overlap exactly when `c ≤ b`. When they do, the union ends at
`max(b, d)`: the `max` matters because the second interval may lie completely inside the first.

**The sweep-line view.** Imagine a vertical line moving left to right. Each start opens an interval (+1), each
end closes one (−1). A merged block is a maximal stretch during which at least one interval is open. Starts and
ends can then be sorted *separately*: which end belongs to which start no longer matters, only the counts do.
This event view is what scales to harder questions ("how many overlap at once?", "total covered length").

## Approaches

### 1. Sort by start, extend or open

**Complexity.** Sorting O(n log n), the pass O(n). Space O(n) for the output.

**Choose it when** asked this question.

> [!NOTE]
> New arrays are created for the output blocks, so the input intervals are not modified through aliasing
> (only reordered by the sort).

<!-- code: sort_merge -->

### 2. Sweep over start and end events

Sort the starts and the ends independently. After `i + 1` starts and `i + 1` ends, everything opened so far is
closed if and only if the next start lies beyond the `i`-th end; that is where a block closes.

**Why the separately sorted arrays work.** The i-th smallest end closes a block exactly when no interval is open
after it, i.e. when the number of starts ≤ that end is `i + 1`; that is the test `starts[i+1] > ends[i]`.

**Complexity.** Two sorts: O(n log n). Sorting primitive arrays is faster than sorting pairs with a comparator.

**Choose it when** the question becomes about counts: 253 Meeting Rooms II is the same two arrays with a running
maximum.

<!-- code: sweep_events -->

## The general form

*Process intervals in sorted order with a small running state:*

| Problem | Sort by | State |
|---|---|---|
| 56 Merge Intervals | start | the open block |
| 57 Insert Interval | already sorted | three phases: before, overlapping, after |
| 252 Meeting Rooms | start | the previous end |
| 253 Meeting Rooms II | events | number open (max) |
| 435 Non-overlapping Intervals, 452 Burst Balloons | **end** | the last chosen end (greedy) |
| 986 Interval List Intersections | two sorted lists | two pointers |
| 759 Employee Free Time | start | gaps between merged blocks |

Sorting by start serves merging; sorting by **end** serves "choose as many disjoint intervals as possible".

## Edge cases

- Intervals that only touch (`[1,4]`, `[4,5]`).
- An interval contained in another, followed by one that overlaps the outer one.
- Unsorted input; identical intervals; a single interval.

## Related problems

- 57 Insert Interval, 252 / 253 Meeting Rooms, 435 Non-overlapping Intervals, 986 Interval List Intersections.
