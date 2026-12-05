## The task

Write the numbers `1, 2, …, n` in binary one after another (`1`, `10`, `11`, …) to form one long binary
number. Return its value modulo 10⁹ + 7.

## Background

**Append one number at a time.** Writing `i` after the current result means shifting the result left by the
number of bits in `i`, then adding `i`. Take the modulus after each step so the numbers stay small.

**Counting bits quickly.** The bit length grows by one exactly when `i` is a power of two
(`i & (i − 1) == 0`).

## Approaches

### 1. Go from 1 to n: shift the result left by the bit length of i and add i, keeping it modulo 10^9 + 7

**Complexity.** O(n) time, O(1) space.

<!-- code: shift_and_add -->

## The general form

*Build a huge number digit block by digit block: shift and add, reducing modulo p as you go.*

- 1680 Concatenation of Consecutive Binary Numbers.
- 1404 Number of Steps to Reduce a Number in Binary Representation to One.

## Edge cases

- `n = 1`.
- Powers of two (one more bit).

## Related problems

- 1404.
