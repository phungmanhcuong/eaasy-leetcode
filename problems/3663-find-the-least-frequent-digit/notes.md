## The task

Return the digit that appears the fewest times in `n` (only digits that appear count). On a tie, return the smaller digit.

## Background

**Count, then pick by (count, digit).**

## Approaches

### 1. Count each digit of n; among the digits that appear, return the one with the smallest count (the smaller digit on a tie)

**Complexity.** O(digits).

<!-- code: rarest_digit -->

## The general form

*"Least frequent, ties by value": count, then take the minimum by (count, value).*

- 3663 Find The Least Frequent Digit.
- 1394 Find Lucky Integer in an Array.

## Edge cases

- A single digit.

## Related problems

- 1394.
