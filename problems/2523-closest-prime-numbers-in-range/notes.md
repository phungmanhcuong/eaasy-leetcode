## The task

Find two primes `a < b` in `[left, right]` with the smallest difference (the smallest `a` on ties). Return `[a, b]`, or
`[−1, −1]`.

## Background

**List the primes with a sieve** (Eratosthenes) up to `right`. The closest pair is always two primes next to each other in
that list, so compare neighbours only.

## Approaches

### 1. Mark the primes up to right with a sieve; walk the primes in [left, right] and keep the closest neighbouring pair (the first one on ties)

**Complexity.** O(right log log right).

<!-- code: sieve_and_neighbours -->

## The general form

See [problem 204](../0204-count-primes/README.md): many prime checks in a range: a sieve.

- 2523 Closest Prime Numbers in Range.
- 204 Count Primes.

## Edge cases

- Fewer than two primes in the range.

## Related problems

- 204.
