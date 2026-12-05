## The task

Each event runs from day `start` to day `end` (inclusive). You can attend at most one event per day, and
attending an event takes just one of its days. Return the most events you can attend.

## Background

**Each day, attend the open event that ends soonest.** On any day, several events may be available. Pick the
one with the **earliest end day**, because the others stay available longer.

**Why it works.** If some plan attends a later-ending event today and the soonest-ending one on a later day
(or not at all), swapping the two never hurts: the soonest-ending one only gets harder to fit later.

**Implementation.** Sort events by start. Go day by day:

1. add the end days of events starting today to a min-heap;
2. throw away end days that are already past;
3. if the heap is not empty, attend the event with the smallest end day.

Skip empty stretches of days to stay fast.

**Related:** 630 (course schedule III), 1751 (events with values), 435, 253.

## Approaches

### 1. Go day by day; add events that start today to a min-heap of end days, drop expired ones, attend the one ending soonest

**Complexity.** O((n + days) log n).

<!-- code: heap_of_end_days -->

## The general form

*Schedule unit tasks with deadlines: always do the one whose deadline is closest.*

- 1353 Maximum Number of Events That Can Be Attended.
- 630 Course Schedule III.
- 621 Task Scheduler.

## Edge cases

- Several events on the same single day (only one).
- Long events that can wait.
- Gaps between events.

## Related problems

- 630, 621.
