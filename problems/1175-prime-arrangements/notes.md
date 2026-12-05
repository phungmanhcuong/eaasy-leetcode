## The task

Count the permutations of `1 … n` in which **prime numbers are at prime indices** (1-indexed), modulo
10⁹ + 7.

## Background

**The condition separates the problem into two independent ones.** Let `p` be the number of primes in
`1 … n`. There are exactly `p` prime indices and `p` prime values, so:

- the primes occupy **exactly** the prime indices, in any order: `p!` ways;
- the other `n − p` numbers occupy the other `n − p` indices, in any order: `(n − p)!` ways.

By the product rule the answer is `p! · (n − p)!`.

(Why "exactly": every prime must sit on a prime index, there are as many primes as prime indices, so no
prime index is left for a non-prime.)

**Counting primes.** A sieve of Eratosthenes (204) or trial division; `n ≤ 100`.

**Modular factorial.** Reduce after every multiplication with 64-bit intermediates; in Python reduce once
at the end.

**The product rule for independent choices** is the first principle of counting: 62 (paths), 1569 (ways to
reorder an array into the same BST: interleavings), 1359 (valid pickup / delivery sequences), 2147.

## Approaches

### 1. Count the primes up to n; the primes can be arranged among the prime indices and the others among the rest: p! * (n - p)!

**Complexity.** O(n log log n) time for the sieve, O(n) space.

<!-- code: factorial_of_both_groups -->

## The general form

*Count arrangements that split into independent groups: multiply the counts of the groups.*

- 1175 Prime Arrangements.
- 204 Count Primes (the sieve).
- 1359 Count All Valid Pickup and Delivery Options.
- 1569 Number of Ways to Reorder Array to Get Same BST.
- 46 Permutations.

## Edge cases

- `n = 1` (no prime: one arrangement).
- `n = 2` (the single prime is fixed at index 2).
- Large `n` (the modulus).

## Related problems

- 204 Count Primes, 1359, 46.
