## The task

A *Harshad number* is divisible by the sum of its digits. If `x` is one, return its digit sum; otherwise return −1.

## Background

**Add the digits, then test divisibility.**

## Approaches

### 1. Add up the digits; if that sum divides x, return it, otherwise -1

**Complexity.** O(log x).

<!-- code: digit_sum_check -->

## The general form

*Digit sums: peel digits with `% 10` and `/ 10`.*

- 3099 Harshad Number.
- 258 Add Digits.

## Edge cases

- One-digit numbers (always Harshad).

## Related problems

- 258.
