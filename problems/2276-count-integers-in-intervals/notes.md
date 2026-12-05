## The task

Integer intervals are added over time. `count()` returns how many integers are covered by at least one interval.

## Background

**Keep the covered parts merged.** Store the intervals sorted and without overlaps, plus the total number of integers
they cover.

**Adding.** Every stored interval that overlaps the new one gets swallowed: remove it (subtract its size), widen the new
interval, and finally insert the result (add its size). Each interval is removed at most once after being added, so this
is cheap on average.

- Java: a `TreeMap` from start to end; `floorEntry(right)` finds the overlapping intervals one by one.
- Python: two sorted lists and binary search find the whole overlapping block at once.

## Approaches

### 1. Keep the covered parts as sorted, non-overlapping intervals plus their total size; add merges every interval that overlaps the new one, fixing the total as it goes

**Complexity.** Amortised O(log n) per add (Java), O(1) per count.

<!-- code: merge_on_add -->

## The general form

See [problem 56](../0056-merge-intervals/README.md): keep intervals merged; on insert, swallow the ones that overlap.

- 2276 Count Integers in Intervals.
- 56 Merge Intervals.
- 715 Range Module.

## Edge cases

- A new interval inside an existing one.
- A new interval covering several old ones.

## Related problems

- 56, 715.
