## The task

Two lists of **closed** intervals are given, each sorted and pairwise disjoint. Return the intersection of
the two lists (as a sorted list of closed intervals).

## Background

**Intersection of two intervals.**

```text
[a, b] ∩ [c, d] = [max(a, c), min(b, d)]      non-empty  ⇔  max(a, c) ≤ min(b, d)
```

Closed intervals: a single common point (`[1, 3]` and `[3, 5]`) is the interval `[3, 3]`.

**Merge-style scan.** Keep one pointer per list. Intersect the two current intervals; then **advance the
pointer whose interval ends first**: everything remaining in the other list starts after... at or after the
other current interval's start, and intervals within a list are disjoint, so the earlier-ending interval
cannot intersect anything further. The later-ending one may still meet the next interval of the other list.

On equal ends either pointer may advance (the next step moves the other one).

Each step advances one pointer: O(m + n).

**The interval toolbox.**

| Operation | Rule |
|---|---|
| overlap test | `max(starts) ≤ min(ends)` (closed) |
| intersection | `[max(starts), min(ends)]` |
| union of overlapping | `[min(starts), max(ends)]` (56) |
| which to drop / advance | the one that ends first (435, 452, here) |

## Approaches

### 1. Intersect the two current intervals, then advance the list whose interval ends first

**Complexity.** O(m + n) time.

<!-- code: two_pointers -->

## The general form

*Sweeping two sorted interval lists in parallel:*

- 986 Interval List Intersections.
- 56 Merge Intervals, 57 Insert Interval.
- 759 Employee Free Time (union, then gaps).
- 1229 Meeting Scheduler (first common slot of a given length).
- 88 Merge Sorted Array (the same two-pointer skeleton on points).

## Edge cases

- An empty list.
- Intervals touching at one point.
- One long interval meeting several short ones.
- Equal end points in both lists.

## Related problems

- 56 Merge Intervals, 1229 Meeting Scheduler, 759.
