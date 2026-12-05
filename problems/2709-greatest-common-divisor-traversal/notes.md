## The task

You can step between two indexes when their numbers share a factor greater than 1. Can every pair of indexes reach each
other (through other indexes)?

## Background

**Connect through primes.** Two numbers share a factor exactly when they share a prime. So join each number with each of its
prime factors in a union-find (the primes are extra nodes). Numbers that share a prime end up in the same group.

**The answer** is yes when all numbers are in one group. A 1 shares nothing with anyone, so it breaks the answer unless it
is alone.

## Approaches

### 1. Two numbers are connected when they share a prime factor; join every number with each of its primes in a union-find; every number must end up in one group (a 1 can never connect)

**Complexity.** O(n · √max).

<!-- code: join_by_primes -->

## The general form

See [problem 1998](../1998-gcd-sort-of-an-array/README.md): "share a factor" links: join numbers through their prime
factors.

- 2709 Greatest Common Divisor Traversal.
- 1998 GCD Sort of an Array.

## Edge cases

- A single number (true).
- A 1 with other numbers (false).

## Related problems

- 1998.
