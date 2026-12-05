## The task

Three children start in three corners of an `n × n` grid and each makes exactly `n − 1` moves to the bottom-right corner. Each room's fruit
is collected once. Return the most fruit collected.

## Background

**The first child has no choice.** From the top-left, reaching the bottom-right in `n − 1` moves means walking the diagonal.

**The other two stay on their own side.** The child from the top-right moves down one row per move, so it stays above the diagonal (it cannot
reach the diagonal early and still finish in time). The child from the bottom-left stays below it. So their paths never meet, and each is a
simple path DP: each step goes to one of 3 neighbouring cells in the next row (or column).

Flipping the grid turns the bottom-left child into a copy of the top-right child.

## Approaches

### 1. The child from the top-left must walk the diagonal; the other two can never cross it, so each is a separate path DP in its own triangle (one moving down, one moving right), each collecting the most fruit

**Complexity.** O(n²).

<!-- code: diagonal_plus_two_dps -->

## The general form

*Several walkers that are forced into separate regions: solve each region on its own.*

- 3363 Find the Maximum Number of Fruits Collected.
- 741 Cherry Pickup.

## Edge cases

- A 2 × 2 grid.

## Related problems

- 741.
