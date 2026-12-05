## The task

Join the non-zero digits of `n` (in order) into a number `x`. Return `x` times the sum of those digits.

## Background

**One pass over the digits** builds `x` and the sum together.

## Approaches

### 1. Join the non-zero digits into a number x, add them up, and return x times that sum

**Complexity.** O(digits).

<!-- code: join_and_multiply -->

## The general form

*Digit filters: read, keep some, rebuild.*

- 3754 Concatenate Non-Zero Digits and Multiply by Sum I.
- 3756 Concatenate Non-Zero Digits and Multiply by Sum II.

## Edge cases

- Only one non-zero digit.

## Related problems

- 3726.
