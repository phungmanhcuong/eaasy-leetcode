## The task

From `(x, y)`, one move adds `m = max(x, y)` to either `x` or `y`. Return the fewest moves from `(sx, sy)` to `(tx, ty)`, or −1.

## Background

**The moved coordinate becomes the bigger one.** After adding `m` to `x`, the new `x` is at least `m`, which is at least `y`. So at `(x, y)` with
`x > y`, the last move changed `x`. Undoing it:

- if `x ≥ 2y`, the old `x` was the max, so `x` was doubled: the old point is `(x/2, y)` (only if `x` is even);
- otherwise the old max was `y`: the old point is `(x − y, y)`.

When `x = y`, the last move came from `(0, y)` or `(x, 0)`; try both. `(0, 0)` can never move.

Undo moves until reaching the start, or until a coordinate drops below it. Coordinates roughly halve every two steps, so this is fast.

## Approaches

### 1. Every move adds max(x, y) to one coordinate, which then becomes the larger one; so from the target, the last move can be undone in only one way (two when x = y); undo moves until reaching the start or going below it

**Complexity.** O(log max).

<!-- code: undo_moves -->

## The general form

*Reachability where forward moves branch but backward moves are forced: work backwards from the target.*

- 3609 Minimum Moves to Reach Target in Grid.
- 780 Reaching Points.

## Edge cases

- The start is the target (0).
- The start is `(0, 0)` (it cannot move).

## Related problems

- 780.
