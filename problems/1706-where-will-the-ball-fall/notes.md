## The task

A box has a diagonal board in each cell: `1` slopes down to the right, `−1` down to the left. A ball is dropped
into the top of each column. For each ball, return the column where it falls out of the bottom, or −1 if it
gets stuck.

## Background

**Simulate one row at a time.** In a cell with board `d`, the ball rolls toward column `col + d`. It gets stuck
if that is outside the box, or if the neighbour's board slopes the **other** way (the two boards form a "V").
Otherwise it continues one row down in the new column.

## Approaches

### 1. Drop each ball row by row: a board sends it right (1) or left (-1); it gets stuck at a wall or a V shape

**Complexity.** O(m · n).

<!-- code: drop_each_ball -->

## The general form

*Movement rules on a grid: simulate each item step by step.*

- 1706 Where Will the Ball Fall.
- 1391 Check if There is a Valid Path in a Grid.

## Edge cases

- A single column (stuck at the wall).
- Balls that pass straight through.

## Related problems

- 1391.
