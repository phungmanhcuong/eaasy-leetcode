## The task

From a cell you may move to any cell below it or to its right (any distance), scoring (new value − old value). Make at least one move.
Return the best total score.

## Background

**Only the ends matter.** The scores of a chain add up to (last value − first value). So pick a start and an end, with the end below or to
the right of the start.

**Best start for each end.** It is the smallest value in the block above and to the left of the end cell (not the cell itself). Keep that
block minimum as you go row by row.

## Approaches

### 1. A chain of moves scores (end value) - (start value), so only the start and end matter; for each end cell, the best start is the smallest value up and to the left of it (not the cell itself); keep a running 2D minimum

**Complexity.** O(m · n).

<!-- code: best_start_before -->

## The general form

*Sums that cancel in the middle: only the first and last items matter.*

- 3148 Maximum Difference Score in a Grid.
- 121 Best Time to Buy and Sell Stock.

## Edge cases

- Every move loses points (the answer is negative).

## Related problems

- 121.
