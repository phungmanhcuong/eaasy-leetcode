## The task

Same as [3870](../3870-count-commas-in-range/), with `n` up to 10¹⁵: count the commas used when writing every number from 1 to `n`.

## Background

**Count by threshold.** Numbers from 10³ up have a first comma, from 10⁶ up a second, …, from 10¹⁵ up a fifth. Add, for each threshold, how many
numbers reach it. With `n` this large, use 64-bit integers.

## Approaches

### 1. Every number from 1,000 on has a first comma, every number from 1,000,000 on a second one, and so on; add up how many numbers pass each threshold

**Complexity.** O(log n).

<!-- code: per_comma_threshold -->

## The general form

*Sum of a step function: count how many items pass each step.*

- 3871 Count Commas in Range II.
- 3870 Count Commas in Range.

## Edge cases

- `n = 10¹⁵` (it has five commas).

## Related problems

- 3870.
