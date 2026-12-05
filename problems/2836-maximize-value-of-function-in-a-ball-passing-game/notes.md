## The task

Player `i` always passes the ball to `receiver[i]`. Starting from player `x`, the ball is passed exactly `k` times (`k` up to
10¹⁰). The score is `x` plus the ids of every player who receives it. Return the best score over all starting players.

## Background

**`k` is too big to simulate.** Use *binary lifting*: precompute jumps of 1, 2, 4, 8, … passes.

- `next[j][i]`: where the ball is after `2ʲ` passes from `i`.
- `gain[j][i]`: the sum of the ids it lands on during those passes.

A jump of `2ʲ` is two jumps of `2ʲ⁻¹` in a row, so each level is built from the one below.

**Put `k` together from its bits.** For example, 13 passes = 8 + 4 + 1. For each start, follow the jumps for the bits set in
`k` and add up the gains. That is about 34 jumps per start.

## Approaches

### 1. Precompute, for every player and every power of two 2^j, where the ball is after 2^j passes and the sum of the ids it passes through; then each start's k passes are put together from the bits of k

**Complexity.** O(n log k).

<!-- code: binary_lifting -->

## The general form

*Follow a fixed "next" pointer k times, for huge k: binary lifting (jumps of powers of two).*

- 2836 Maximize Value of Function in a Ball Passing Game.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- A player who passes to himself.
- Huge `k` (sums above 32 bits).

## Related problems

- 1483.
