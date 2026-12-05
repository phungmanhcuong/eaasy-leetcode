## The task

There are `x` flowers on one side and `y` on the other (`1 ≤ x ≤ n`, `1 ≤ y ≤ m`). Alice and Bob take turns picking one flower; the one
who takes the last flower wins. Alice goes first. Count the pairs `(x, y)` where Alice wins.

## Background

**Only the total matters.** Players take one flower per turn, so Alice takes the last one exactly when `x + y` is odd.

**Count pairs with an odd total:** (odd `x`, even `y`) plus (even `x`, odd `y`). That works out to `n · m / 2`, rounded down.

## Approaches

### 1. Alice wins exactly when the total number of flowers is odd; count the pairs with one odd and one even number: that is n * m / 2 rounded down

**Complexity.** O(1).

<!-- code: odd_total -->

## The general form

*Take-one-at-a-time games: the winner depends only on the parity of the total.*

- 3021 Alice and Bob Playing Flower Game.
- 292 Nim Game.

## Edge cases

- `n = m = 1` (0).

## Related problems

- 292.
