## The task

A number is *beautiful* if it has as many even digits as odd digits and is divisible by `k`. Count the beautiful numbers from
`low` to `high`.

## Background

**Count up to a bound, then subtract:** answer = `f(high) − f(low − 1)`.

**Digit DP.** Build the number from the left, one digit at a time. Remember:

- the balance (even digits minus odd digits so far),
- the remainder of the number so far modulo `k`,
- whether we are still equal to the bound ("tight"),
- whether the number has started (leading zeros are not digits).

At the end, the number is beautiful if the balance is 0 and the remainder is 0.

## Approaches

### 1. Count up to a bound with a digit DP that remembers (even digits minus odd digits, remainder mod k, still equal to the bound?, started?); answer = count(high) - count(low - 1)

**Complexity.** O(d² · k · 10) for `d` digits.

<!-- code: digit_dp -->

## The general form

See [problem 2719](../2719-count-of-integers/README.md): count numbers up to a bound with a digit rule: digit DP; for
divisibility, carry the remainder.

- 2827 Number of Beautiful Integers in the Range.
- 2719 Count of Integers.

## Edge cases

- Numbers with an odd number of digits (never beautiful).

## Related problems

- 2719.
