## The task

A robot goes from the top-left to the bottom-right of a grid, moving only right or down. A cell with value 1 is a mirror: arriving while moving right
turns you down, and arriving while moving down turns you right. Count the paths, modulo 10⁹ + 7.

## Background

**Remember how you arrived.** At a mirror, where you can go depends on the direction you came in. So count, for each cell, the paths that arrive
moving right and those that arrive moving down.

- An empty cell: every path may leave right or down.
- A mirror: right-movers must go down, down-movers must go right.

## Approaches

### 1. Count paths cell by cell, keeping how many arrive moving right and how many arrive moving down; an empty cell lets you leave either way, while a mirror sends right-movers down and down-movers right

**Complexity.** O(m · n).

<!-- code: paths_with_mirrors -->

## The general form

*Grid paths where a cell's rule depends on how you arrived: add the arrival direction to the DP.*

- 3665 Twisted Mirror Path Count.
- 62 Unique Paths.

## Edge cases

- Mirrors that force you off the grid (those paths end).

## Related problems

- 62.
