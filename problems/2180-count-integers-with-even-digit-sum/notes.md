## The task

Count the numbers from 1 to `num` (at most 1,000) whose digit sum is even.

## Background

**Small range: check each number.** (There is also a formula: roughly half the numbers qualify, and the digit sum of
`num` decides the rounding.)

## Approaches

### 1. Check the digit sum of every number from 1 to num

**Complexity.** O(num · log num).

<!-- code: digit_sums -->

## The general form

*Small ranges: check every number.*

- 2180 Count Integers With Even Digit Sum.
- 1281 Subtract the Product and Sum of Digits of an Integer.

## Edge cases

- `num = 1` (0).

## Related problems

- 1281.
