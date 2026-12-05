## The task

Count the commas used when writing every number from 1 to `n` with a comma every three digits (1,000 and 12,345 have one comma each).

## Background

**Count by threshold.** Numbers from 1,000 up have at least one comma; numbers from 1,000,000 up have a second one; and so on. So the total is the
sum, over the thresholds 10³, 10⁶, …, of how many numbers from 1 to `n` reach the threshold.

## Approaches

### 1. Every number from 1,000 on has a first comma, every number from 1,000,000 on a second one, and so on; add up how many numbers pass each threshold

**Complexity.** O(log n).

<!-- code: per_comma_threshold -->

## The general form

*Sum of a step function: count how many items pass each step.*

- 3870 Count Commas in Range.
- 3871 Count Commas in Range II.

## Edge cases

- `n` below 1,000 (0).

## Related problems

- 3871.
