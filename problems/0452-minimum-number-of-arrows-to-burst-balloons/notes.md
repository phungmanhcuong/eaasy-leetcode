## The task

Balloons are intervals `[start, end]` on the x-axis. An arrow shot straight up at position `x` bursts every
balloon with `start ≤ x ≤ end`. Return the minimum number of arrows needed to burst all balloons.

## Background

**The dual of interval scheduling.** A set of pairwise disjoint balloons needs one arrow each, so the answer is
at least the size of the largest set of pairwise **non-overlapping** intervals; and it turns out to be exactly
that. The algorithm is therefore the greedy of [problem 435](../0435-non-overlapping-intervals/README.md), with
one change in the comparison.

**Greedy by right end.** Sort by right end. Take the first balloon not yet burst: some arrow must hit it, and
shooting at its **right end** is the best possible position, because every other remaining balloon ends at or
after that point, so moving the arrow left can only lose balloons. That arrow bursts every balloon that starts
at or before it. Repeat with the next balloon that survived.

```text
if start > position of the last arrow:   a new arrow at this balloon's end
```

**Touching counts as overlapping here.** `[1, 2]` and `[2, 3]` are burst by one arrow at `x = 2`. So the test is
strict (`start > arrow`), whereas in problem 435 touching intervals were compatible (`start ≥ lastEnd`). The
one character between `>` and `≥` is the difference between the two problems.

**Sorting by left end** also works with a different invariant: maintain the **intersection** of the current
group (its right end is the minimum of the ends seen); a balloon that starts beyond it begins a new group.

**The comparator trap.** Coordinates span the full 32-bit range. A comparator written as `a[1] − b[1]`
overflows for `−2³¹`-ish against `2³¹`-ish values and sorts wrongly. Use `Integer.compare`.

## Approaches

### 1. Sort by right end; shoot at the right end of the first balloon not yet burst

**Complexity.** O(n log n) for the sort.

**Choose it when** asked this question.

<!-- code: sort_by_end -->

### 2. Sort by left end; keep the common part of the current group, start a new group when it becomes empty

**Complexity.** O(n log n).

**Choose it when** you think in terms of "groups of balloons that share a point".

<!-- code: sort_by_start_shrink -->

## The general form

See the interval table in [problem 435](../0435-non-overlapping-intervals/README.md). *Cover or stab intervals
with the fewest points:*

- 452 Minimum Number of Arrows (one point per interval).
- 757 Set Intersection Size At Least Two (two points per interval: the same sort with a tie-break).
- 1326 Minimum Number of Taps, 1024 Video Stitching, 45 Jump Game II (cover a segment with the fewest
  intervals: extend the reach greedily).
- 253 Meeting Rooms II (the maximum number of intervals over one point).

## Edge cases

- Balloons that touch at one coordinate (one arrow).
- Coordinates near ±2³¹ (the comparator must not subtract).
- Identical or nested balloons.
- A single balloon.

## Related problems

- 435 Non-overlapping Intervals, 56 Merge Intervals, 757 Set Intersection Size At Least Two, 253 Meeting Rooms II.
