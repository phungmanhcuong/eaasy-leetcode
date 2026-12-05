## The task

Choose as few intervals as possible from `availableIntervals` so that every point of every target interval lies in a chosen one. Points between targets
do not need covering. Return the count, or −1.

## Background

**Merge the targets first.** Targets that overlap or touch form one stretch. Different stretches have a gap between them (a real gap, since the
intervals cover all real points, not just whole numbers).

**Greedy from the left.** Keep the point up to which everything is covered. The first uncovered point is either the start of the next stretch, or just
after the covered point. Among the intervals that start no later than that point, pick the one that reaches furthest. Its end becomes the new covered
point (it may also cover later stretches). If even the furthest one does not get past the uncovered point, the answer is −1. Picking the furthest
reach is never worse than any other choice.

## Approaches

### 1. Merge the target intervals that overlap or touch; then cover them from left to right, each time picking, among the available intervals that start no later than the first point still uncovered, the one that reaches furthest

**Complexity.** O((a + t) log(a + t)) for sorting.

<!-- code: greedy_cover -->

## The general form

*Cover a set of segments with the fewest intervals: greedy, always taking the furthest reach among the intervals that can start the cover.*

- 4086 Minimum Interval Selection to Cover Target Intervals.
- 1024 Video Stitching.

## Edge cases

- Two available intervals that only touch (they cover the shared point, so no gap).
- One available interval covering several targets.

## Related problems

- 1024, 1326.
