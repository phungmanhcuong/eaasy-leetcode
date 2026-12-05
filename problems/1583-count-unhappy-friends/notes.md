## The task

`n` friends (an even number) are split into pairs. Each friend has a ranked list of the others. Friend `x`,
paired with `y`, is *unhappy* if there is a friend `u`, paired with `v`, such that `x` prefers `u` over `y`
**and** `u` prefers `x` over `v`. Count the unhappy friends.

## Background

**Rank tables make "prefers" a single lookup.** Turn each list into `rank[x][y]` = the position of `y` in
`x`'s list. Then "x prefers u over y" is just `rank[x][u] < rank[x][y]`.

**Check each friend.** For friend `x`, go through the friends `x` ranks above its partner, and test whether
any of them ranks `x` above their own partner. With `n ≤ 500` that is at most 250,000 checks.

## Approaches

### 1. Turn each preference list into a rank table; friend x is unhappy if some u that x prefers over x's partner also prefers x over u's own partner

**Complexity.** O(n²) time and space.

<!-- code: rank_table -->

## The general form

*Many "who prefers whom" questions: precompute a rank table.*

- 1583 Count Unhappy Friends.
- 1366 Rank Teams by Votes.

## Edge cases

- Two friends (nobody can be unhappy).

## Related problems

- 1366.
