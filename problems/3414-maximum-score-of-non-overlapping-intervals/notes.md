## The task

Each interval `[l, r, weight]`. Pick at most 4 intervals that do not overlap (sharing an end point counts as overlapping) with the largest total
weight. If several choices tie, return the one whose sorted list of indexes is smallest in dictionary order.

## Background

**Classic weighted interval DP, with a count.** Sort by start. `best[i][t]` is the best choice among the intervals from position `i` on, using at
most `t` of them. Either skip interval `i`, or take it and continue at the first interval that starts after it ends (binary search).

**Ties.** Compare choices by weight first, then by their sorted index lists. Since at most 4 indexes are kept, storing and comparing the lists is
cheap. In Python, storing `(−weight, indexes)` lets `min` do both comparisons at once.

## Approaches

### 1. Sort by start; best[i][t] = the best choice (largest weight, then smallest sorted index list) using intervals from position i on, picking at most t; either skip interval i or take it and jump to the first interval starting after it ends

**Complexity.** O(n log n).

<!-- code: pick_up_to_four -->

## The general form

*Weighted interval scheduling with a limit on the count: DP over (position, picks left) plus a binary search for the next interval.*

- 3414 Maximum Score of Non-overlapping Intervals.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- Equal weights (the index order decides).
- Intervals that only touch (they overlap).

## Related problems

- 1235.
