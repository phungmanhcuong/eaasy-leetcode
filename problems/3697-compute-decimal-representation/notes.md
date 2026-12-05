## The task

Write `n` as a sum of numbers like `500`, `30`, `7` (a non-zero digit followed by zeros), one per non-zero digit, from largest to smallest.

## Background

**Each non-zero digit gives one part:** the digit times its place value.

## Approaches

### 1. Write each non-zero digit times its place value (500, 30, 7 for 537), from the largest place down

**Complexity.** O(digits).

<!-- code: digit_times_place -->

## The general form

*Place value: digit × 10^position.*

- 3697 Compute Decimal Representation.
- 1689 Partitioning Into Minimum Number Of Deci-Binary Numbers.

## Edge cases

- Zero digits (skipped).

## Related problems

- 1689.
