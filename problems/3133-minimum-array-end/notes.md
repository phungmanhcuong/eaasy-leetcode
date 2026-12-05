## The task

Build a strictly increasing array of `n` positive numbers whose AND is exactly `x`. Return the smallest possible last number.

## Background

**Every number keeps all bits of `x`.** Otherwise the AND would lose a bit. So each number is `x` with some extra bits switched on, in the
places where `x` has a 0 ("free spots").

**Count through the free spots.** The smallest increasing choice uses the values 0, 1, 2, …, `n − 1` written in binary into the free
spots (the first number is `x` itself). So the last number is `x` with `n − 1` written into its free spots.

## Approaches

### 1. Every number must keep all bits of x; the free spots are the 0 bits of x; the n numbers are x with the values 0, 1, ..., n - 1 written into those free spots, so the last one uses n - 1

**Complexity.** O(log n + log x).

<!-- code: fill_zero_bits -->

## The general form

*Numbers that must keep some bits: count in binary through the free bit positions.*

- 3133 Minimum Array End.
- 2939 Maximum Xor Product.

## Edge cases

- `n = 1` (just `x`).

## Related problems

- 2939.
