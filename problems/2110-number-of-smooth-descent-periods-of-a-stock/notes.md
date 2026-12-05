## The task

A *smooth descent period* is one or more days in a row where each day's price is exactly 1 less than the day before
(a single day counts). Count them.

## Background

**Count by end day.** If the current run of "exactly 1 less" days has length `r`, then `r` smooth periods end today
(starting at each day of the run). Add `r` for every day.

## Approaches

### 1. Keep the length of the current run where each price is exactly 1 less than the day before; each day ends that many smooth periods

**Complexity.** O(n).

<!-- code: run_lengths -->

## The general form

*Count subarrays with a step-by-step rule: the run length is the number of subarrays ending here.*

- 2110 Number of Smooth Descent Periods of a Stock.
- 413 Arithmetic Slices.

## Edge cases

- One day (1).

## Related problems

- 413.
