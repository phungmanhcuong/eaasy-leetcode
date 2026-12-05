## The task

Day by day, `rains[i] > 0` means it rains on that lake and fills it; `0` means a dry day on which you may
empty one lake of your choice. If it rains on a lake that is already full, it floods. Return a plan (`−1` on
rain days, the lake to empty on dry days) that avoids every flood, or `[]` if impossible.

## Background

**Act only when you must.** Nothing needs to be decided until a lake is about to get rain a second time.
At that moment it must have been emptied on some dry day **between** its previous rain and today.

**Which dry day?** Use the **earliest** unused dry day after the previous rain. Later dry days are more
flexible (they come after more rains), so they should be kept for later needs. A sorted set of unused dry
days finds that day with one search.

**Unused dry days** can empty any lake (even an empty one); we write 1.

**Checking.** Many plans can work: the tests check that a returned plan avoids every flood, and that `[]`
is returned only when no plan exists.

## Approaches

### 1. Keep the dry days in a sorted set; when a full lake gets rain again, dry it on the first dry day after its last rain

**Complexity.** O(n log n) in Java; the Python list removal makes it O(n²) in the worst case, fine for
typical inputs.

<!-- code: dry_days_sorted -->

## The general form

*Greedy with deadlines: when a need appears, use the earliest resource that can serve it.*

- 1488 Avoid Flood in The City.
- 630 Course Schedule III.
- 1353 Maximum Number of Events That Can Be Attended.

## Edge cases

- A dry day only before the first rain on a lake (useless for it).
- Extra dry days.
- No dry days at all.

## Related problems

- 1353, 630.
