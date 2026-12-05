## The task

Interval `[a, b)` is *covered* by `[c, d)` if `c ≤ a` and `b ≤ d`. Remove every covered interval and return
how many remain.

## Background

**Sort so that a covering interval always comes first.** Sort by start (small first). For equal starts, put
the **longer** interval first, because it covers the shorter ones with the same start.

**Then one scan is enough.** Every earlier interval starts at or before the current one. The current
interval is covered by one of them exactly when its end is **not past the farthest end seen so far**. Keep
that farthest end; count the intervals that go beyond it.

**The tie-break matters.** With `[1, 2]` and `[1, 4]` sorted shorter-first, the scan would see `[1, 2]`
first and wrongly keep it.

**Related interval problems:** 56 (merge intervals), 435 (remove overlaps), 452 (arrows), 1024, 986.

## Approaches

### 1. Sort by start ascending and end descending; an interval is covered iff its end does not pass the farthest end seen so far

**Complexity.** O(n log n) time.

<!-- code: sort_and_track_end -->

## The general form

*Interval problems: sort by one end, then sweep while tracking the other.*

- 1288 Remove Covered Intervals.
- 56 Merge Intervals.
- 435 Non-overlapping Intervals, 452 Minimum Number of Arrows to Burst Balloons.

## Edge cases

- Intervals with the same start (the longer covers the shorter).
- Intervals with the same end.
- Overlapping but not covering.

## Related problems

- 56, 435, 452.
