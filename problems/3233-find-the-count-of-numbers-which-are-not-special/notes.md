## The task

A number is *special* if it has exactly 2 proper divisors (divisors other than itself). Count the numbers in `[l, r]` that are **not**
special.

## Background

**Special numbers are squares of primes.** A number with exactly 2 proper divisors has exactly 3 divisors in total, and only `p²` (with `p`
prime) has that: 1, `p` and `p²`.

**Count them with a sieve.** `p²` up to 10⁹ means `p` up to about 31,623. Sieve the primes up to `√r` and count those whose square lands in
`[l, r]`. Subtract from the size of the range.

## Approaches

### 1. A number has exactly 2 proper divisors only when it is the square of a prime; count the prime squares in [l, r] with a sieve up to sqrt(r) and subtract

**Complexity.** O(√r log log r).

<!-- code: prime_squares -->

## The general form

*"Exactly 3 divisors" means the square of a prime.*

- 3233 Find the Count of Numbers Which Are Not Special.
- 1952 Three Divisors.

## Edge cases

- A tiny range with no prime square.

## Related problems

- 1952.
