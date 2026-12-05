## The task

One item arrives per day; `arrivals[i]` is its type. In every window of `w` days, at most `m` kept items may share a type. Return the fewest items to
throw away.

## Background

**Keep greedily.** Go day by day. Keep today's item if its type has fewer than `m` kept items in the last `w` days; otherwise throw it away. Keeping
an earlier item instead of a later one is never worse: the earlier item leaves the window sooner, freeing room earlier.

## Approaches

### 1. Go day by day keeping counts of the kept items in the last w days; keep today's item if its type has fewer than m kept in the window, otherwise discard it (keeping earlier items is never worse, since later windows only lose them sooner)

**Complexity.** O(n).

<!-- code: keep_if_room -->

## The general form

*Limit per window: keep greedily from the left, with a sliding count of what was kept.*

- 3679 Minimum Discards to Balance Inventory.
- 2009 Minimum Number of Operations to Make Array Continuous.

## Edge cases

- `w = 1` (no limit across days).

## Related problems

- 1838.
