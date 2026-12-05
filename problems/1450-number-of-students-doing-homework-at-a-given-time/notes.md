## The task

Each student did homework from `startTime[i]` to `endTime[i]` (both included). How many were doing homework
at `queryTime`?

## Background

**Check each interval.** A student counts when `start ≤ query ≤ end`.

## Approaches

### 1. Count students whose start time is at most the query time and whose end time is at least it

**Complexity.** O(n).

<!-- code: count_covering -->

## The general form

*Does an interval contain a point: compare with both ends.*

- 1450 Number of Students Doing Homework at a Given Time.
- 1854 Maximum Population Year.

## Edge cases

- The query exactly at a start or end time (counts).

## Related problems

- 1854.
