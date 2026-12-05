## The task

Count arrays of length `n` with values from 1 to `m` where exactly `k` neighbouring pairs are equal. Return the count modulo 10⁹ + 7.

## Background

**Build the array left to right.**

- Pick which `k` of the `n − 1` neighbour pairs are equal: `C(n − 1, k)` ways.
- The first value: `m` choices.
- At an "equal" spot the value is forced. At each of the other `n − 1 − k` spots the value must change: `m − 1` choices.

Multiply: `C(n − 1, k) · m · (m − 1)^(n − 1 − k)`. Factorials and modular inverses give the binomial coefficient.

## Approaches

### 1. Choose which k of the n - 1 neighbour pairs are equal: C(n - 1, k); the first value has m choices, each of the other n - 1 - k 'change' spots has m - 1 choices

**Complexity.** O(n + log n).

<!-- code: choose_equal_spots -->

## The general form

*Count sequences by where they change: choose the change spots, then multiply the choices at each spot.*

- 3405 Count the Number of Arrays with K Matching Adjacent Elements.
- 1863 Sum of All Subset XOR Totals.

## Edge cases

- `m = 1` (only works if `k = n − 1`).
- `k = 0`.

## Related problems

- 1863.
