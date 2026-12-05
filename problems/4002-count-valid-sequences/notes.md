## The task

Count the ordered lists of `k` positive integers that add up to `n` and whose product is even. Return the count modulo 10⁹ + 7.

## Background

**Count the opposite.** A product is even unless every number is odd. So count all lists and subtract the all-odd ones.

- **All lists:** splitting `n` into `k` positive parts is choosing `k − 1` cut points among `n − 1` gaps: `C(n − 1, k − 1)`.
- **All odd:** write each part as `2a + 1` with `a ≥ 0`. Then the `a`s add up to `(n − k)/2`, which needs `n − k` even. Splitting that into `k`
  non-negative parts gives `C((n − k)/2 + k − 1, k − 1)`.

Factorials and inverse factorials modulo 10⁹ + 7 give the binomials.

## Approaches

### 1. Count all ways to split n into k positive parts (C(n - 1, k - 1)) and subtract the ways where every part is odd (writing each part as 2a + 1 gives C((n - k)/2 + k - 1, k - 1) when n - k is even); the rest have an even product

**Complexity.** O(n).

<!-- code: all_minus_all_odd -->

## The general form

*"At least one item has property P": all arrangements minus those where none has it.*

- 4002 Count Valid Sequences.
- 1155 Number of Dice Rolls With Target Sum.

## Edge cases

- `k = n` (only all ones, whose product is odd: 0).

## Related problems

- 1155.
