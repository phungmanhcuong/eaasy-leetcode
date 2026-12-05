## The task

Count the odd numbers from `low` to `high` (both included).

## Background

**Count from 1, then subtract.** There are `(x + 1) / 2` odd numbers from 1 to `x` (rounded down). The odd
numbers below `low` number `low / 2`. So the answer is `(high + 1) / 2 − low / 2`. No loop needed, which
matters because the numbers go up to 10⁹.

## Approaches

### 1. Odd numbers from 1 to x: (x + 1) / 2; subtract the ones below low

**Complexity.** O(1).

<!-- code: odd_count_formula -->

## The general form

*Count in a range: count up to `high`, subtract the count below `low`.*

- 1523 Count Odd Numbers in an Interval Range.
- 357 Count Numbers with Unique Digits.

## Edge cases

- `low = high`.
- Ranges starting at 0.

## Related problems

- 357.
