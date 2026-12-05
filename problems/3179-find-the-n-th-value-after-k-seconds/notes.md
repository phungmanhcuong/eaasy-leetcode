## The task

Start with `n` ones. Every second, each value becomes the sum of itself and all values before it. Return the last value after `k` seconds,
modulo 10⁹ + 7.

## Background

**Just repeat prefix sums.** `n` and `k` are at most 1000, so `k` passes of prefix sums are fast. (The result is also the binomial
coefficient `C(n + k − 1, k)`.)

## Approaches

### 1. Each second replaces the array with its prefix sums; do it k times (taking the remainder each time) and return the last value

**Complexity.** O(n · k).

<!-- code: repeat_prefix_sums -->

## The general form

*Repeated prefix sums of ones: Pascal's triangle (binomial coefficients).*

- 3179 Find the N-th Value After K Seconds.
- 118 Pascal's Triangle.

## Edge cases

- `n = 1` (always 1).

## Related problems

- 118.
