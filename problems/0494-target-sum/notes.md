## The task

Put a `+` or a `−` in front of every number of an array and evaluate the expression. Count the sign assignments
that give exactly `target`.

## Background

**Brute force** tries all 2ⁿ assignments (n ≤ 20: about a million, borderline acceptable). Two DP formulations
do much better because the sum of the numbers is small (at most 1000).

**1. Layer by layer: totals reachable after each number.** Keep a map *running total → number of ways*. Each
number splits every entry into two (`total + x` and `total − x`). The totals stay within `[−S, S]`, so there are
at most `2S + 1` entries per layer: O(n·S). Direct, and it needs no insight.

**2. The reduction to subset sum.** Let `P` be the sum of the numbers that get `+` and `N` the sum of those that
get `−`:

```text
P − N = target
P + N = S (the total)          ⟹          P = (S + target) / 2
```

So the question is: **how many subsets have sum `(S + target) / 2`?** That is the counting version of the 0/1
knapsack (problem 416 asked whether such a subset exists):

```text
ways[0] = 1;      for each number x:   for t from want down to x:   ways[t] += ways[t − x]
```

with the inner loop **downwards** so that each number is used once.

Two immediate consequences of the algebra:

- if `S + target` is odd, or `|target| > S`, the answer is 0;
- the table has only `(S + target)/2 + 1` cells and no negative indices.

**Zeros.** A 0 can take either sign without changing the total: each zero doubles the count. The DP handles it
automatically (`ways[t] += ways[t − 0]` doubles every entry); hand-written special cases for zeros are where
bugs appear.

**The transferable step:** turning *"assign + or − to each element"* into *"choose the subset that gets +"*.
Problem 1049 (Last Stone Weight II) is the same reduction asking for the closest achievable split.

## Approaches

### 1. Reduce to counting subsets with a fixed sum, then a 0/1 knapsack count

**Complexity.** O(n · (S + target)/2) time, O(S) space.

**Choose it when** asked this question; state the derivation.

<!-- code: subset_sum_count -->

### 2. DP over the numbers with a map from running total to number of ways

**Complexity.** O(n · S) time, O(S) space.

**Choose it when** you want the direct formulation.

<!-- code: sums_reachable_map -->

## The general form

See the knapsack tables in problems 322, 377 and 416.

| Problem | Reduction |
|---|---|
| 494 Target Sum | count subsets with sum (S + target) / 2 |
| 416 Partition Equal Subset Sum | does a subset with sum S / 2 exist |
| 1049 Last Stone Weight II | subset sum closest to S / 2 |
| 2518 Number of Great Partitions | count subsets with sum < k, subtract from all |
| 282 Expression Add Operators | signs and products: no reduction, backtracking |

## Edge cases

- Zeros in the array (each doubles the count).
- A target outside `[−S, S]`, or of the wrong parity.
- A negative target.
- A single element.

## Related problems

- 416 Partition Equal Subset Sum, 1049 Last Stone Weight II, 518 Coin Change II, 282 Expression Add Operators.
