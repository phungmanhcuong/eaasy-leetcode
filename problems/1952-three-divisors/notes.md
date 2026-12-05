## The task

Does `n` have exactly three divisors?

## Background

**Count divisors in pairs** up to `√n`. (Exactly three divisors happens only for squares of primes: 1, p, p².)

## Approaches

### 1. Count the divisors up to the square root (in pairs) and check there are exactly 3

**Complexity.** O(√n).

<!-- code: count_divisors -->

## The general form

*Divisor counts: test up to √n, count pairs.*

- 1952 Three Divisors.
- 1390 Four Divisors.

## Edge cases

- `n = 1` (one divisor).

## Related problems

- 1390.
