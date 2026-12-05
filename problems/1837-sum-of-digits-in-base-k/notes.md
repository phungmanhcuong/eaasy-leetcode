## The task

Write `n` in base `k` and return the sum of its digits (read as base-10 numbers).

## Background

**`n % k` is the last digit in base `k`**; dividing by `k` removes it. Repeat until `n` is 0.

## Approaches

### 1. Repeatedly take n % k as the next digit and divide n by k; add the digits

**Complexity.** O(log_k n).

<!-- code: base_k_digits -->

## The general form

*Digits in base k: repeated `% k` and `/ k`.*

- 1837 Sum of Digits in Base K.
- 1780 Check if Number is a Sum of Powers of Three.

## Edge cases

- `n < k` (one digit).

## Related problems

- 1780.
