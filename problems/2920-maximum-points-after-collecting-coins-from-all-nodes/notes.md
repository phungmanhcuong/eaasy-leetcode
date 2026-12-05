## The task

A tree is rooted at 0, and every node has some coins. You collect coins from the top down: a node only after its parent. At each
node, choose one:

- take all its coins and get `coins − k` points (this can be negative), or
- take `coins / 2` points (rounded down), and halve the coins of every node below it.

Return the most points.

## Background

**What a node needs to know.** Only how many halvings happened above it. Halvings add up: after `h` of them, a node has
`coins >> h`.

**Halvings stop mattering fast.** Coins are at most 10⁴ < 2¹⁴, so after 14 halvings every node has 0. So `h` only needs to go up
to about 14.

**Tree DP.** `best(node, h)` is the most points from this subtree when `h` halvings happened above it:

- option 1: `(coins >> h) − k + sum of best(child, h)`,
- option 2: `(coins >> (h + 1)) + sum of best(child, h + 1)`.

Work from the leaves up.

## Approaches

### 1. Coins are at most 10^4, so after 14 halvings everything is 0; best(node, h) = the most points in a subtree when h halvings already happened above; at each node either take coins / 2^h - k, or take half of that and add one more halving for the subtree

**Complexity.** O(14 n).

<!-- code: halving_dp -->

## The general form

*Tree DP where a choice affects everything below: add the "effect so far" to the state, and cap it when it stops mattering.*

- 2920 Maximum Points After Collecting Coins From All Nodes.
- 337 House Robber III.

## Edge cases

- Negative points from the first option (`k` bigger than the coins).

## Related problems

- 337.
