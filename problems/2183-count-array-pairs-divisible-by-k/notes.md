## The task

Count the pairs `i < j` with `nums[i] · nums[j]` divisible by `k`.

## Background

**Only `gcd(x, k)` matters.** The part of `x` that shares nothing with `k` cannot help to divide by `k`. So
`x · y` is divisible by `k` exactly when `gcd(x, k) · gcd(y, k)` is.

**Few groups.** `gcd(x, k)` is a divisor of `k`, and `k ≤ 10⁵` has at most 128 divisors. Group the numbers by it and
check every pair of groups instead of every pair of numbers.

## Approaches

### 1. Only gcd(x, k) matters for whether x * y is divisible by k; group the numbers by that gcd (a divisor of k, so few groups) and check every pair of groups

**Complexity.** O(n log k + d²), where `d` is the number of divisors of `k`.

<!-- code: gcd_groups -->

## The general form

*Divisibility of products: reduce each number to its gcd with k, then count by groups.*

- 2183 Count Array Pairs Divisible by K.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- Pairs within the same group.

## Related problems

- 1010.
