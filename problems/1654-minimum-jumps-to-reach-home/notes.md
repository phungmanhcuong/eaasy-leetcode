## The task

A bug starts at 0 and wants to reach `x`. It can jump forward `a` or backward `b`, but never backward twice in
a row, never onto a forbidden position, and never below 0. Return the fewest jumps, or −1.

## Background

**BFS finds the fewest jumps.** But the rule "no two backward jumps in a row" means a position alone is not
enough: we must also know **whether we just jumped back**. So the state is `(position, last jump was back)`.

**How far forward can it be worth going?** The bug might have to overshoot `x` and come back. It can be shown
that positions above `max(x, largest forbidden position) + a + b` are never needed: anything that goes higher
can be rearranged to stay below. That keeps the search finite.

## Approaches

### 1. BFS over (position, did the last jump go back?); never two backward jumps in a row; positions above max(x, largest forbidden) + a + b are never needed

**Complexity.** O(limit) time and space.

<!-- code: bfs_pos_and_last_move -->

## The general form

*Shortest moves with rules about the previous move: put that memory into the BFS state.*

- 1654 Minimum Jumps to Reach Home.
- 1293 Shortest Path in a Grid with Obstacles Elimination.
- 864 Shortest Path to Get All Keys.

## Edge cases

- Already home (0).
- Having to overshoot and jump back.
- Home unreachable (−1).

## Related problems

- 1293, 864.
