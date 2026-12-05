## The task

Join `nums[0]` with `nums[1]`, `nums[2]` with `nums[3]`, and so on, by writing their digits one after the other. Return the smallest joined number.

## Background

**Join as text.** Write both numbers as text, join them, and read the result as a number (at most 8 digits, so it fits in 32 bits).

## Approaches

### 1. Join each pair's digits as text, turn it back into a number, and keep the smallest

**Complexity.** O(n).

<!-- code: join_pairs -->

## The general form

*Digit concatenation: work with the decimal text.*

- 4097 Minimum Value of Merged Integers.
- 2894 Divisible and Non-divisible Sums Difference.

## Edge cases

- Short first numbers (`34` + `7` = `347`).

## Related problems

- 179.
