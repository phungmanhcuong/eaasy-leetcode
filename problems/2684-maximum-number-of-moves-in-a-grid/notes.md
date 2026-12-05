## The task

Start in any cell of the first column. Each move goes one column right (up-right, right or down-right) into a strictly
bigger value. Return the most moves you can make.

## Background

**Go column by column.** Every cell in the first column is a possible start. A cell in the next column is reachable if one
of its three left neighbours is reachable and smaller. The answer is the last column that still has a reachable cell.

## Approaches

### 1. Start with every cell of the first column reachable; go column by column, marking a cell reachable if a neighbour in the previous column (up-left, left, down-left) is reachable and smaller; the answer is the last column reached

**Complexity.** O(m · n).

<!-- code: reach_columns -->

## The general form

*Paths that always move one column right: DP column by column.*

- 2684 Maximum Number of Moves in a Grid.
- 931 Minimum Falling Path Sum.

## Edge cases

- No move possible (0).

## Related problems

- 931.
