## The task

A subset (of positions) is *good* if the product of its numbers is a product of **different** primes (each prime at
most once). Numbers are from 1 to 30. Count good subsets, modulo 10⁹ + 7.

## Background

**Only 10 primes exist up to 30** (2, 3, 5, …, 29). A number that contains a prime twice (4, 8, 9, 12, …) can never be
used. Every other number from 2 to 30 is a set of primes: a 10-bit mask.

**A good subset uses numbers whose masks do not overlap.** DP over masks: `ways[mask]` = the ways to choose numbers
whose primes are exactly `mask`. For each usable value `x` (with `count[x]` copies), choose at most one copy:
`ways[m] += ways[m without x's primes] · count[x]`. Going through masks from high to low uses each value at most
once.

**1s are special.** They add no primes, so each 1 can be in or out freely: multiply by `2^(number of 1s)`. The
subset must contain at least one number above 1.

## Approaches

### 1. Only numbers 2..30 with no repeated prime factor can be used; give each a mask of its 10 possible primes; count subsets whose masks do not overlap with a DP over masks; each 1 can be added or not (times 2 per 1)

**Complexity.** O(30 · 2¹⁰).

<!-- code: prime_masks -->

## The general form

*Products with distinct primes: small values give small prime masks; DP over masks.*

- 1994 The Number of Good Subsets.
- 2572 Count the Number of Square-Free Subsets.

## Edge cases

- Only 1s (0).
- Repeated values (choose one copy).

## Related problems

- 2572.
