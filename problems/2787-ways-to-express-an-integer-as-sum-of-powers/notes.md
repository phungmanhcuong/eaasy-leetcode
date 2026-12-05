## The task

Count the ways to write `n` as a sum of `x`-th powers of **different** positive integers, modulo 10⁹ + 7.

## Background

**A counting knapsack.** The pieces are `1ˣ, 2ˣ, 3ˣ, …` up to `n`. Each can be used at most once. `ways[s]` counts the sets
that add up to `s`. Adding a piece `p` gives `ways[s] += ways[s − p]`, going from high `s` to low so `p` is not used twice.

## Approaches

### 1. The usable pieces are 1^x, 2^x, ... up to n, each at most once; count the ways to reach each sum with a 0/1 knapsack, going from high sums to low

**Complexity.** O(n · n^(1/x)).

<!-- code: count_knapsack -->

## The general form

*Count sets of distinct pieces with a given sum: 0/1 knapsack counting.*

- 2787 Ways to Express an Integer as Sum of Powers.
- 518 Coin Change II.

## Edge cases

- `x = 1` (sums of distinct integers).

## Related problems

- 518.
