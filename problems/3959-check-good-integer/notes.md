## The task

Return true if (sum of the squares of the digits) − (sum of the digits) is at least 50.

## Background

**One pass over the digits.** Each digit `d` adds `d² − d` to the difference.

## Approaches

### 1. Go through the digits adding d*d - d, and compare the total with 50

**Complexity.** O(number of digits).

<!-- code: squares_minus_digits -->

## The general form

*Digit formulas: one loop with % 10.*

- 3959 Check Good Integer.
- 1281 Subtract the Product and Sum of Digits of an Integer.

## Edge cases

- A difference of exactly 50 (good).

## Related problems

- 3945.
