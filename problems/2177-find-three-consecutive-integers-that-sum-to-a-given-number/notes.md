## The task

Return three consecutive integers that add up to `num`, or an empty list.

## Background

**The sum of three in a row is three times the middle one:** `(x − 1) + x + (x + 1) = 3x`. So `num` must be divisible
by 3, and the middle number is `num / 3`.

## Approaches

### 1. (x - 1) + x + (x + 1) = 3x, so num must be divisible by 3 and x = num / 3

**Complexity.** O(1).

<!-- code: divide_by_three -->

## The general form

*Sums of consecutive numbers: write them around the middle number.*

- 2177 Find Three Consecutive Integers That Sum to a Given Number.
- 829 Consecutive Numbers Sum.

## Edge cases

- `num = 0` (−1, 0, 1).
- Values above 32 bits.

## Related problems

- 829.
