## The task

Count the non-empty subsets (by position) whose product has no square factor other than 1. The numbers are from 1 to 30.
Return the count modulo 10⁹ + 7.

## Background

**Square-free means no prime used twice.** Numbers up to 30 only use the 10 primes up to 29. A number that already
contains a prime twice (4, 8, 9, 12, …) can never be used. Every other number is a set of primes: a 10-bit mask.

**DP over masks**, as in [problem 1994](../1994-the-number-of-good-subsets/README.md). `ways[mask]` counts subsets whose
product uses exactly those primes. Add each number in turn: it can join any subset whose mask does not share its primes.
Going through masks from high to low uses each number at most once. The number 1 has an empty mask, so it can join
anything (doubling the counts).

Subtract 1 at the end for the empty subset.

## Approaches

### 1. Numbers up to 30 have primes from a set of 10; a square-free product means no prime twice; ways[mask] counts subsets using exactly these primes; add each usable number (one by one) to subsets that do not share its primes

**Complexity.** O(n · 2¹⁰).

<!-- code: prime_mask_dp -->

## The general form

See [problem 1994](../1994-the-number-of-good-subsets/README.md): products without repeated primes: prime masks and a
DP over them.

- 2572 Count the Number of Square-Free Subsets.
- 1994 The Number of Good Subsets.

## Edge cases

- Only 1s.
- Numbers with a squared prime (skipped).

## Related problems

- 1994.
