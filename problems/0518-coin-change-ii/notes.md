## The task

Count the **combinations** of coins (unlimited supply of each denomination) that add up to `amount`. Two
combinations are the same if they use the same number of each coin: order does not matter.

## Background

The counting sibling of problem 322 (fewest coins), and the mirror image of problem 377 (which counts
**ordered** sequences). The entire difference between 518 and 377 is the **order of two loops**.

**Combinations: coin types in the outer loop.**

```text
ways[0] = 1
for each coin:                       ← one coin type at a time
    for a from coin to amount:       ← upwards, so the same coin can be reused
        ways[a] += ways[a − coin]
```

After processing the first `i` coin types, `ways[a]` counts the combinations that use **only those types**. A
combination such as `2 + 2 + 1` is assembled in exactly one way: all its 1s are added during the pass of coin
1, all its 2s during the pass of coin 2. Each multiset is counted once.

**If the loops are swapped** (amounts outside, coins inside), every amount considers every coin as the *last*
one, so `1 + 2 + 2`, `2 + 1 + 2` and `2 + 2 + 1` are all counted: that is problem 377.

**The 2-D view behind the 1-D array.** Let `count(i, a)` be the number of combinations for amount `a` using
coin types `i, i+1, …`:

```text
count(i, a) = count(i + 1, a)            (use no more coins of type i)
            + count(i, a − coin_i)       (use one more; type i stays available)
```

"Stays available" (`i`, not `i + 1`) is the unbounded knapsack; in the 0/1 knapsack (problem 416, 494) the
second term would move on to `i + 1`, which in the 1-D form becomes the **downward** inner loop.

Summary of the family's three switches: *coins outside vs amounts outside* (combinations vs permutations),
*upwards vs downwards* (unlimited vs once), *sum vs min/max* (count vs optimise).

## Approaches

### 1. DP with the coins in the outer loop: each combination is counted once

**Complexity.** O(amount × coins) time, O(amount) space.

**Choose it when** asked this question.

<!-- code: dp_coins_outer -->

### 2. Recursion on (coin index, remaining amount): use this coin again or move to the next

**Complexity.** O(amount × coins) states.

**Choose it when** deriving the recurrence; it makes "each type in a fixed order" explicit.

<!-- code: memo_top_down -->

## The general form

See the tables in problems 322 and 377.

| Problem | Items reusable | Order matters | Loop structure |
|---|---|---|---|
| 518 Coin Change II | yes | no | items outer, totals upwards |
| 377 Combination Sum IV | yes | yes | totals outer, items inner |
| 494 Target Sum, 416 | no | no | items outer, totals downwards |
| 322 Coin Change, 279 | yes | (minimum) | either order |
| 39 Combination Sum | yes | no | backtracking with a start index (lists the combinations) |

## Edge cases

- Amount 0 (one combination: use nothing).
- No way to form the amount (0).
- Coins larger than the amount.
- Coins given in any order (the count does not depend on it).

## Related problems

- 322 Coin Change, 377 Combination Sum IV, 39 Combination Sum, 416 Partition Equal Subset Sum.
