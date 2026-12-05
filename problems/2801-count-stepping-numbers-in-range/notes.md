## The task

A *stepping number* is one where every two neighbouring digits differ by exactly 1 (like 321 or 1010). Count the stepping
numbers between `low` and `high` (both given as strings, up to 100 digits), modulo 10⁹ + 7.

## Background

**Count up to a bound, then subtract.** Let `f(X)` count stepping numbers from 1 to `X`. The answer is
`f(high) − f(low)`, plus 1 if `low` itself is a stepping number (the subtraction removed it).

**Digit DP for `f(X)`.** Build the number one digit at a time, from the left. Remember:

- the last digit (the next one must be 1 away from it),
- whether we are still equal to `X` so far ("tight"; then the next digit cannot go above `X`'s digit),
- whether the number has started (leading zeros do not count as digits).

## Approaches

### 1. Count stepping numbers from 1 up to a bound with a digit DP (position, last digit, still equal to the bound?, started?); answer = count(high) - count(low) + (low itself if it is a stepping number)

**Complexity.** O(d · 10 · 10) for `d` digits.

<!-- code: digit_dp -->

## The general form

See [problem 2719](../2719-count-of-integers/README.md): count numbers up to a bound with a digit rule: digit DP with a
"tight" flag, then subtract.

- 2801 Count Stepping Numbers in Range.
- 2719 Count of Integers.

## Edge cases

- `low = high`.
- Single digits (all are stepping numbers).

## Related problems

- 2719.
