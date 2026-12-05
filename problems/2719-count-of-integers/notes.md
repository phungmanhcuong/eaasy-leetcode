## The task

Count the integers `x` with `num1 ≤ x ≤ num2` (both given as strings, up to 22 digits) whose digit sum is between `min_sum`
and `max_sum`. Return the count modulo 10⁹ + 7.

## Background

**Count up to a bound, then subtract.** Let `f(X)` count the good numbers from 0 to `X`. Then the answer is
`f(num2) − f(num1)`, plus 1 if `num1` itself is good (the subtraction removed it).

**Digit DP for `f(X)`.** Build the number digit by digit from the left. Keep the digit sum so far and whether we are still
equal to `X` so far ("tight"). While tight, the next digit cannot be bigger than `X`'s digit; once we went below, any digit
0–9 is allowed. Memoise on (position, sum) for the non-tight states.

## Approaches

### 1. Count the numbers up to a bound whose digit sum is in [min_sum, max_sum] with a digit DP (position, digit sum so far, still equal to the bound?); answer = count(num2) - count(num1) + (num1 itself if it qualifies)

**Complexity.** O(d · S · 10) for `d` digits and digit sums up to `S`.

<!-- code: digit_dp -->

## The general form

See [problem 2376](../2376-count-special-integers/README.md): count numbers up to a bound with a digit rule: digit DP with
a "tight" flag.

- 2719 Count of Integers.
- 2376 Count Special Integers.
- 1012 Numbers With Repeated Digits.

## Edge cases

- `num1 = num2`.
- Numbers far beyond 64 bits.

## Related problems

- 2376, 1012.
