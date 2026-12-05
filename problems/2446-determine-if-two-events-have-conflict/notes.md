## The task

Two events on the same day have start and end times "HH:MM" (both included). Do they overlap?

## Background

**Two ranges overlap** when each one starts no later than the other one ends.

**No need to convert the times.** With two-digit hours and minutes, "HH:MM" strings sort the same way as the times.

## Approaches

### 1. Two time ranges overlap when each one starts no later than the other ends; times in HH:MM form compare correctly as text

**Complexity.** O(1).

<!-- code: compare_times -->

## The general form

*Do two intervals overlap? `start1 ≤ end2` and `start2 ≤ end1`.*

- 2446 Determine if Two Events Have Conflict.
- 2409 Count Days Spent Together.

## Edge cases

- One event ends exactly when the other starts (a conflict).

## Related problems

- 2409.
