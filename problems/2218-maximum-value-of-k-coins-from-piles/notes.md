## The task

There are piles of coins. Each move takes the top coin of any pile. With exactly `k` moves, return the most total value.

## Background

**From each pile you take some number from the top.** So the choice per pile is just "how many": 0, 1, 2, … coins,
worth the sum of the top ones (prefix sums).

**Group knapsack.** `dp[j]` = the best value using `j` coins from the piles seen so far. For a new pile, try every count
`t` taken from it: `dp[j − t] + top[t]`. Use a fresh array per pile so each pile is used once.

## Approaches

### 1. From each pile you take some number of coins from the top; dp[j] = best value using j coins over the piles seen so far; for each new pile try taking 0, 1, 2, ... coins (prefix sums)

**Complexity.** O(k · total coins).

<!-- code: pile_knapsack -->

## The general form

*Knapsack where each group offers several options, and you pick at most one option per group.*

- 2218 Maximum Value of K Coins From Piles.
- 1155 Number of Dice Rolls With Target Sum.

## Edge cases

- Taking a whole pile.
- A big coin deep inside a pile.

## Related problems

- 1155.
