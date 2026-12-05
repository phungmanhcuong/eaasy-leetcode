## The task

Add 1 to any number, `k` times in total. Return the largest possible product of all numbers, modulo 10⁹ + 7.

## Background

**Raise the smallest number.** Adding 1 to `x` multiplies the product by `(x + 1) / x`, which is biggest when `x` is
smallest. A min-heap gives the smallest number each time.

**Take the modulo only at the end,** when multiplying. Comparing numbers must use the real values, not values after the
modulo.

## Approaches

### 1. Always add 1 to the smallest number (a min-heap): that raises the product by the largest factor; then multiply everything mod 10^9 + 7

**Complexity.** O((n + k) log n).

<!-- code: raise_smallest -->

## The general form

*Spread increments to maximise a product: always raise the smallest.*

- 2233 Maximum Product After K Increments.
- 1675 Minimize Deviation in Array.

## Edge cases

- Zeros (raise them first).
- No increments.

## Related problems

- 1675.
