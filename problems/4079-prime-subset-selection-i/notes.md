## The task

Pick as many different primes up to `n` as possible with total at most `s`. Return them in increasing order (any best choice is accepted).

## Background

**Smallest first.** For a fixed count `k`, the smallest possible total is the sum of the `k` smallest primes. So take primes from the smallest up
while the total fits. The sieve can stop as soon as the next prime no longer fits.

Several choices can share the best count (for example `[2, 3, 5]` and `[3, 5, 7]` for `n = 15, s = 15`), so the tests check the count, the sum and that
every number is a prime up to `n`.

## Approaches

### 1. To fit the most primes under the limit, take the smallest ones first (any other choice of k primes sums to at least as much); sieve the primes up to n and add them in order while the sum stays within s

**Complexity.** O(n log log n).

<!-- code: smallest_primes -->

## The general form

*Most items under a budget: take the cheapest first.*

- 4079 Prime Subset Selection I.
- 1833 Maximum Ice Cream Bars.

## Edge cases

- `s < 2` (empty list).

## Related problems

- 4081, 1833.
