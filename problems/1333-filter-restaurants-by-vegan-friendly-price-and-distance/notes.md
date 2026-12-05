## The task

Each restaurant is `[id, rating, veganFriendly, price, distance]`. Keep those that pass the filters (vegan
if required, price and distance within limits) and return their ids sorted by rating, highest first; for
equal ratings, larger id first.

## Background

**Filter, then sort by two keys.** The vegan filter only applies when `veganFriendly = 1`; when it is 0,
every restaurant passes that check. Sort by `(rating, id)`, both descending (negate them for an ascending
sort).

**Related "sort by several keys" problems:** 937 (log files), 1366 (rank teams), 1636.

## Approaches

### 1. Keep restaurants meeting the three conditions, sort by rating then id (both largest first), return the ids

**Complexity.** O(n log n).

<!-- code: filter_sort -->

## The general form

*Filter records, then sort by a key with tie-breaks.*

- 1333 Filter Restaurants by Vegan-Friendly, Price and Distance.
- 937 Reorder Data in Log Files.
- 1366 Rank Teams by Votes.

## Edge cases

- `veganFriendly = 0` (that filter is off).
- Nothing passes (empty).
- Equal ratings (larger id first).

## Related problems

- 937, 1366.
