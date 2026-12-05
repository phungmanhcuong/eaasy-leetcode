## The task

Among `1 … n`, add up the numbers **not** divisible by `m`, and separately the numbers that **are** divisible. Return the first
sum minus the second.

## Background

**Two formulas.**

- All numbers: `1 + 2 + … + n = n(n + 1) / 2`.
- Multiples of `m`: `m + 2m + … + km = m · k(k + 1) / 2`, with `k = n / m`.

The non-divisible sum is the total minus the multiples, so the answer is `total − 2 · multiples`.

## Approaches

### 1. The total of 1..n is n(n+1)/2; the multiples of m add up to m * (1 + 2 + ... + n/m); the answer is total - 2 * multiples

**Complexity.** O(1).

<!-- code: sum_formula -->

## The general form

*Sums of numbers with a divisibility rule: use the formula for 1 + 2 + … + k.*

- 2894 Divisible and Non-divisible Sums Difference.
- 2652 Sum Multiples.

## Edge cases

- `m = 1` (every number is a multiple).

## Related problems

- 2652.
