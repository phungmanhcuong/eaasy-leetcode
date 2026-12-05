## The task

List the divisors of `n` in increasing order. Return the `k`-th one, or −1 if there are fewer than `k`.

## Background

**Simple way:** test every number from 1 to `n`. O(n), fine for `n ≤ 1000`.

**Faster: divisors come in pairs.** Every divisor `d` below `√n` has a partner `n / d` above `√n`. So:

1. walk `d = 1, 2, …` up to `√n` and count the divisors found (the small ones, in order);
2. if `k` is not reached yet, walk the small divisors **backwards**; their partners `n / d` are the large
   divisors in increasing order.

Careful with perfect squares: `√n` is its own partner and must be counted once.

**Related:** 1390 (four divisors), 1362.

## Approaches

### 1. Count small divisors up to the square root; if k is beyond them, count back through the matching large divisors n / d

**Complexity.** O(√n) time.

<!-- code: small_then_large -->

## The general form

*Divisors of n: test up to √n, the rest are partners n / d.*

- 1492 The kth Factor of n.
- 1390 Four Divisors.

## Edge cases

- `k` larger than the number of divisors (−1).
- Perfect squares.
- `n = 1`.

## Related problems

- 1390.
