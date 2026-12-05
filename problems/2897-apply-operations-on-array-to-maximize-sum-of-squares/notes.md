## The task

One operation picks two numbers `a` and `b` and replaces them with `a AND b` and `a OR b`. After any number of operations,
choose `k` numbers and return the largest sum of their squares, modulo 10⁹ + 7.

## Background

**Bits only move around.** For each bit position, the operation keeps the number of numbers that have that bit. It can move a
bit from one number to another, and it can gather bits together.

**Squares reward piling up.** `(a + b)² > a² + b²`, so it is best to make some numbers as big as possible. Build the `k` numbers
one at a time: each takes every bit that is still available.

## Approaches

### 1. The operation moves bits between numbers but never changes how many numbers have each bit; to get the biggest sum of squares, pile the bits up: build k numbers one at a time, each taking every bit still available

**Complexity.** O(31 · (n + k)).

<!-- code: build_from_bits -->

## The general form

*AND/OR swaps keep the bit counts per position: think in bit counts, then rebuild the numbers greedily.*

- 2897 Apply Operations on Array to Maximize Sum of Squares.
- 2425 Bitwise XOR of All Pairings.

## Edge cases

- `k` equal to the array length.

## Related problems

- 2425.
