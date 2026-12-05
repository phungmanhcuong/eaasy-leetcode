## The task

Return all pairs of primes `x ≤ y` with `x + y = n`, sorted by `x`.

## Background

**Sieve of Eratosthenes.** Mark all primes up to `n` once. Then try every `x` up to `n / 2` and keep it when both `x` and
`n − x` are prime. Stopping at `n / 2` lists each pair once.

## Approaches

### 1. Mark primes up to n with a sieve; for every prime x up to n / 2, keep the pair if n - x is also prime

**Complexity.** O(n log log n).

<!-- code: sieve_pairs -->

## The general form

*Many prime checks up to n: one sieve.*

- 2761 Prime Pairs With Target Sum.
- 204 Count Primes.

## Edge cases

- `n` below 4 (no pairs).
- Odd `n` (only 2 + (n − 2) can work).

## Related problems

- 204.
