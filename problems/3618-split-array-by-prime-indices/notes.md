## The task

Put the numbers at prime indexes in group A and all other numbers in group B. Return `|sum(A) − sum(B)|`.

## Background

**A sieve marks the prime indexes.** Then one pass adds each number to the right group (or adds and subtracts into one running difference).

## Approaches

### 1. Add the numbers at prime indexes into one sum and the rest into another (a sieve marks the prime indexes); return the absolute difference

**Complexity.** O(n log log n).

<!-- code: prime_index_sums -->

## The general form

*Group by an index property: precompute the property (here a sieve), then one pass.*

- 3618 Split Array by Prime Indices.
- 204 Count Primes.

## Edge cases

- Indexes 0 and 1 are not prime.

## Related problems

- 204.
