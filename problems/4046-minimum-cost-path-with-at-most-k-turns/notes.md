## The task

Walk from the top-left to the bottom-right cell, moving up, down, left or right, changing direction at most `k` times. The cost is the sum of the
visited cells (a cell counts again each time it is visited). Return the cheapest cost, or −1.

## Background

**Straight runs.** A path with `t` turns is `t + 1` straight runs. Let `best[t][dir][cell]` be the cheapest way to reach `cell` with exactly `t` turns
so far, the last move going in direction `dir`.

**Filling one layer.** For a direction, visit the cells so that the cell behind comes first (for "right", go left to right). A cell is reached either
by continuing straight from the cell behind (same layer), or by turning at the cell behind: arriving there in a different direction with one turn
fewer (the previous layer). Layer 0 starts with the first move out of the top-left cell.

Costs are never negative, so no straight run needs to repeat, and each layer is one sweep per direction.

## Approaches

### 1. A path with t turns is t + 1 straight runs; best[t][cell][dir] = cheapest way to reach cell moving in dir after exactly t turns, found by sweeping each direction across the grid: continue straight from the previous cell, or turn there from a different direction of layer t - 1

**Complexity.** O(k · m · n · 4).

<!-- code: straight_runs_by_turns -->

## The general form

*Paths with a limit on direction changes: layers by number of turns, with a straight-line sweep inside each layer.*

- 4046 Minimum Cost Path with At Most K Turns.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- `k = 0` (only a single straight line, so only a single row or column works).
- A 1 × 1 grid (just the start cell).

## Related problems

- 1368.
