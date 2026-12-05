## The task

Return the largest prime number at most `n` that equals `2 + 3 + 5 + …` (a sum of consecutive primes starting from 2), or 0 if there is none.

## Background

**Running sums of the primes.** A sieve finds the primes up to `n`. Add them one by one while the sum stays at most `n`, and keep the largest running sum
that is prime.

## Approaches

### 1. Add the primes 2, 3, 5, ... one by one while the running sum stays at most n; among those running sums, return the largest that is itself prime (0 if none)

**Complexity.** O(n log log n).

<!-- code: prime_prefix_sums -->

## The general form

*Sums of consecutive primes: a sieve plus running sums.*

- 3770 Largest Prime from Consecutive Prime Sum.
- 204 Count Primes.

## Edge cases

- `n < 2` (0).

## Related problems

- 204.
