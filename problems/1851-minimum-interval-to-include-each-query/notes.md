## The task

For each query point, return the size of the smallest interval that contains it (size = right − left + 1), or −1.

## Background

**Answer the queries from left to right (offline).** Sort intervals by start and queries by value. For each query,
add every interval that has started into a heap ordered by size. An interval at the top that already ended
before the query can be thrown away for good: all later queries are even further right. Then the top is the
smallest interval containing the query.

## Approaches

### 1. Sort intervals by start and queries by value; for each query add every interval that has started into a heap by size, drop intervals that already ended, and the top is the answer

**Complexity.** O((n + q) log n).

<!-- code: sorted_sweep_heap -->

## The general form

*Queries about intervals at points: sweep the points in order, keep active intervals in a heap.*

- 1851 Minimum Interval to Include Each Query.
- 1847 Closest Room.
- 253 Meeting Rooms II.

## Edge cases

- A point covered by no interval (−1).

## Related problems

- 1847, 253.
