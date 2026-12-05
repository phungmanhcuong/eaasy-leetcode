## The task

`powers` is the shortest list of powers of 2 that adds up to `n`, sorted. For each query `[left, right]`, return the
product of `powers[left..right]`, modulo 10⁹ + 7.

## Background

**The powers are the 1-bits of `n`.** Each 1-bit is one power of 2, and the binary form is the shortest way to write `n`.

**Multiply by adding exponents.** `2^a · 2^b = 2^(a + b)`. So add the exponents in the query range and compute one power.
There are at most 30 powers, so each query is short.

## Approaches

### 1. The powers are the 1-bits of n, smallest first; a product of powers of 2 is 2 raised to the sum of their exponents; add the exponents for each query and compute that power mod 10^9 + 7

**Complexity.** O(30 + q · 30).

<!-- code: exponent_sums -->

## The general form

*Products of powers of one base: add the exponents.*

- 2438 Range Product Queries of Powers.
- 231 Power of Two.

## Edge cases

- `n` is itself a power of 2 (one entry).

## Related problems

- 231.
