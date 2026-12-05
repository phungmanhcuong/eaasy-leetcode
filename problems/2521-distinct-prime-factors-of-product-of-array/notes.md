## The task

Return how many different primes divide the product of all the numbers.

## Background

**Never compute the product** (it is huge). A prime divides the product exactly when it divides one of the numbers. So
factor each number and collect its primes in a set.

## Approaches

### 1. The primes of a product are the primes of its factors; factor each number by trial division and collect the primes in a set

**Complexity.** O(n · √max).

<!-- code: collect_primes -->

## The general form

*Prime factors of a product: the union of each factor's primes.*

- 2521 Distinct Prime Factors of Product of Array.
- 2507 Smallest Value After Replacing With Sum of Prime Factors.

## Edge cases

- Repeated primes (count once).

## Related problems

- 2507.
