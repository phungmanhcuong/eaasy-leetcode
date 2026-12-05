## The task

Merge the occupied intervals that overlap or touch (`[1, 1]` and `[2, 2]` become `[1, 2]`), then remove every point of the free range. Return the
remaining intervals, sorted, using as few intervals as possible.

## Background

**Merge first.** Sort by start; an interval joins the previous merged one if it starts at most one past its end.

**Then cut.** The free range can split a merged interval into a part before it and a part after it (either may be empty). The pieces left never touch
each other, so the list is already as short as possible.

## Approaches

### 1. Sort and merge intervals that overlap or touch, then cut the free range out of each merged interval, keeping the part before it and the part after it

**Complexity.** O(n log n).

<!-- code: merge_then_cut -->

## The general form

*Interval clean-up: merge, then subtract a range from each piece.*

- 3975 Filter Occupied Intervals.
- 1272 Remove Interval (paid; not in this repo).

## Edge cases

- The free range covers everything (empty list).
- The free range sits inside one interval (it splits in two).

## Related problems

- 56, 57.
