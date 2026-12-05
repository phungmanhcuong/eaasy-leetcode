## The task

A number is *good* if every two neighbouring digits differ by at most `k`. Count the good numbers from `l` to `r` (up to 10¹⁵).

## Background

**Digit DP.** Count good numbers from 1 to `x` digit by digit. The state is the position, the previous digit (or "not started yet", for leading zeros),
and whether the number so far still matches `x`'s digits. A digit is allowed if it is within `k` of the previous one. The answer is
`count(r) − count(l − 1)`.

## Approaches

### 1. Count good numbers up to x with a digit DP that remembers the previous digit (or that the number has not started); the answer is count(r) - count(l - 1)

**Complexity.** O(16 · 11 · 10).

<!-- code: adjacent_digit_dp -->

## The general form

*Count numbers in a range by a rule on neighbouring digits: digit DP remembering the previous digit.*

- 3966 Count Good Integers in a Range.
- 2801 Count Stepping Numbers in Range.

## Edge cases

- `k = 9` (every number is good).
- `k = 0` (only numbers with all digits equal).

## Related problems

- 2801, 3906.
