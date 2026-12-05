## The task

You have 100 dollars. A purchase is rounded to the nearest multiple of 10 (a 5 rounds up). Return what is left.

## Background

**Rounding trick.** Add 5, then cut off the last digit (integer division by 10, times 10). For 15 that gives 20; for 14 it
gives 10.

## Approaches

### 1. Round the price to the nearest multiple of 10 (a 5 rounds up) by adding 5 and cutting the last digit; subtract it from 100

**Complexity.** O(1).

<!-- code: round_to_ten -->

## The general form

*Round to the nearest multiple of m: `(x + m/2) / m * m`.*

- 2806 Account Balance After Rounded Purchase.
- 2769 Find the Maximum Achievable Number.

## Edge cases

- A price ending in 5 (rounds up).

## Related problems

- 2769.
