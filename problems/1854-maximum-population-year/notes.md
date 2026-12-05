## The task

Each person lives from their birth year up to (not including) their death year. Return the earliest year with the
most people alive.

## Background

**A difference array.** Add 1 at each birth and subtract 1 at each death; a running sum then gives the population
for every year. Only 101 years are possible.

## Approaches

### 1. +1 at each birth year and -1 at each death year; a running sum gives the population of each year; take the earliest maximum

**Complexity.** O(n + 101).

<!-- code: year_deltas -->

## The general form

*Counting overlaps of intervals: +1 at the start, −1 at the end, then a running sum.*

- 1854 Maximum Population Year.
- 1109 Corporate Flight Bookings.

## Edge cases

- A death year equal to another birth year (they do not overlap).

## Related problems

- 1109.
