## The task

Two robots start in the top row: one in the left corner, one in the right corner. Each step, both move down
one row, to the cell below-left, below or below-right. They collect the cherries on the cells they visit; a
cell visited by both counts only once. Return the most cherries they can collect together.

## Background

**Move the robots together.** Both robots are always in the same row. So the situation after each row is
described by just two numbers: robot 1's column and robot 2's column.

**DP row by row.** For each pair of columns, keep the best total so far. To go to the next row, each robot
has 3 moves, so 9 move pairs. Add the cherries of the two new cells, but only once if both robots land on the
same cell.

**Size.** With 70 columns there are 4,900 column pairs, times 9 moves, times 70 rows: about 3 million steps.

**Why not plan each robot alone?** The best path for one robot might steal the cherries the other one needed.
Moving them together handles the "shared cell" rule correctly.

**Related:** 741 (cherry pickup: a harder version going there and back), 64 (minimum path sum).

## Approaches

### 1. Both robots move down one row at a time; state = (column of robot 1, column of robot 2); try all 9 move pairs; count a shared cell once

**Complexity.** O(rows · cols² · 9) time, O(cols²) space.

<!-- code: dp_both_robots -->

## The general form

*Two walkers that move in step: DP over both positions at once.*

- 1463 Cherry Pickup II.
- 741 Cherry Pickup.
- 64 Minimum Path Sum.

## Edge cases

- One row.
- A grid where both robots want the same cells.

## Related problems

- 741, 64.
