## The task

Count the pairs of closed intervals that share at least one point (up to 10⁵ intervals).

## Background

**Count the pairs that miss.** Two intervals share no point exactly when one ends before the other starts. Each such pair is counted once: from the
interval that ends first. For each interval, binary search in the sorted starts finds how many start after its end. Subtract these from all
`n(n − 1)/2` pairs.

## Approaches

### 1. Two intervals miss each other exactly when one ends before the other starts; for each interval, count the starts after its end with binary search on the sorted starts, and subtract all such pairs from n(n - 1)/2

**Complexity.** O(n log n).

<!-- code: all_minus_apart -->

## The general form

*Count overlapping pairs: count the separated ones (end before start) and subtract.*

- 4057 Number of Intersecting Interval Pairs II.
- 4056 Number of Intersecting Interval Pairs I.

## Edge cases

- Intervals that only touch (they share a point).

## Related problems

- 4056.
