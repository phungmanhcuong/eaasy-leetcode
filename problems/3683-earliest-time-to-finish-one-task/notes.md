## The task

Each task `[start, duration]` ends at `start + duration`. Return the earliest time at which some task is finished.

## Background

**Take the smallest end time.**

## Approaches

### 1. Each task ends at start + duration; return the smallest end time

**Complexity.** O(n).

<!-- code: earliest_end -->

## The general form

*"Earliest of many": compute each one, take the minimum.*

- 3683 Earliest Time to Finish One Task.
- 1450 Number of Students Doing Homework at a Given Time.

## Edge cases

- Equal end times.

## Related problems

- 1450.
