## The task

The array holds every number from 1 to `2^p − 1` in binary. You may swap a bit between two numbers (same position)
as often as you like. Return the smallest possible **non-zero** product, modulo 10⁹ + 7.

## Background

**Make the numbers as unequal as possible.** For a fixed sum, a product is smallest when the numbers are pushed
apart. Pair `x` with `top − 1 − x` (they add up to `2^p − 2`); swapping bits turns each such pair into `1` and
`2^p − 2`. The largest number `2^p − 1` is left alone. (Turning anything into 0 is not allowed: the product must be
non-zero.)

There are `2^(p−1) − 1` such pairs, so:

```text
product = (2^p − 1) · (2^p − 2)^(2^(p−1) − 1)
```

The exponent is huge (up to 2⁵⁹), so use fast modular power.

## Approaches

### 1. Bit swaps can pair up the numbers into (1, 2^p - 2); the minimum product is (2^p - 1) * (2^p - 2)^(2^(p-1) - 1), computed with fast modular power

**Complexity.** O(p).

<!-- code: pairs_formula -->

## The general form

*Minimise a product with a fixed total: push values to the extremes.*

- 1969 Minimum Non-Zero Product of the Array Elements.
- 1922 Count Good Numbers.

## Edge cases

- `p = 1` (just the number 1).

## Related problems

- 1922.
