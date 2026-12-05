## The task

Find the minimum size of a set of integers `S` such that **every** interval `[a, b]` contains at least **two**
elements of `S`.

## Background

The "at least one point per interval" version is the classic stabbing problem (452, arrows and balloons):
sort by right end and put a point at the right end of every interval that is not yet hit. This problem asks
for two points; the greedy keeps the same shape.

**Process intervals by increasing right end.** When an interval still needs points, choosing them **as far
right as possible** helps the most later intervals (all of which end at or after this one). So new points are
always the interval's largest elements.

**Only the two largest chosen points matter.** Because intervals arrive by right end, an interval `[a, b]`
contains a chosen point `p` iff `p ≥ a` (all chosen points are ≤ `b`). Let `second < last` be the two largest
points chosen so far:

| Situation | Points inside | Action |
|---|---|---|
| `a > last` | 0 | add `b − 1` and `b` |
| `second < a ≤ last` | 1 | add `b`; now `second = last`, `last = b` |
| `a ≤ second` | ≥ 2 | nothing |

**The tie-break.** For equal right ends, process the interval with the **larger left end** first (the narrower
one). Otherwise a wide interval might add the single point `b` when `last == b` already... which would be a
duplicate: with the narrow one first, the wide one is already satisfied. Sorting by `(end ascending, start
descending)` rules this out: in the middle case `last < b` is then guaranteed.

**Correctness sketch (exchange argument).** In any optimal solution, the points used to satisfy the interval
with the smallest right end can be moved to that interval's two largest positions without breaking any other
interval; induct on the remaining intervals.

**Generalisation.** For "at least k points per interval" the same greedy keeps, per interval, how many of its
points are already chosen and adds the missing ones from the right end downwards (skipping already-chosen
positions).

## Approaches

### 1. Sort by right end (ties: larger left first); add the largest points of an interval only when it lacks them

**Complexity.** O(n log n) time, O(1) extra space.

<!-- code: greedy_two_largest -->

## The general form

See the interval table in [problem 435](../0435-non-overlapping-intervals/README.md).

*Hit every interval with as few points as possible: sort by right end, place points at the right.*

- 452 Minimum Number of Arrows to Burst Balloons (one point per interval).
- 757 Set Intersection Size At Least Two (two points).
- 435 Non-overlapping Intervals, 646 (the dual: most disjoint intervals).
- 1024 Video Stitching, 45 Jump Game II (cover a range with few intervals).
- 2589 Minimum Time to Complete All Tasks (each interval needs `duration` points).

## Edge cases

- Intervals sharing exactly one point (one more point needed).
- Equal right ends (the tie-break).
- Nested intervals (the inner one drives the choice).
- A single interval (2).

## Related problems

- 452 Minimum Number of Arrows to Burst Balloons, 435, 2589 Minimum Time to Complete All Tasks.
