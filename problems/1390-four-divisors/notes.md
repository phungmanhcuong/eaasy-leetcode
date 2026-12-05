## The task

For each number that has **exactly four** divisors, add up those divisors. Return the total over all such
numbers.

## Background

**Divisors come in pairs.** If `d` divides `x`, so does `x / d`, and one of the two is at most `√x`. So test
`d = 1 … √x` and record both `d` and `x / d` (just once when they are equal).

**Stop early.** As soon as more than four divisors are found, that number is out.

**Which numbers have exactly four divisors?** Products of two different primes (`p · q`: 1, p, q, pq) and
cubes of a prime (`p³`: 1, p, p², p³). A perfect square always has an odd number of divisors.

**Related:** 1492 (the k-th factor), 1362, 204.

## Approaches

### 1. List divisors in pairs (d, x / d) up to the square root; stop early after more than four

**Complexity.** O(n · √max).

<!-- code: divisor_pairs -->

## The general form

*Divisors of x: test up to √x, take pairs.*

- 1390 Four Divisors.
- 1492 The kth Factor of n.
- 1362 Closest Divisors.

## Edge cases

- Primes (two divisors).
- Squares (an odd number of divisors).
- Prime cubes like 8.

## Related problems

- 1492, 1362.
