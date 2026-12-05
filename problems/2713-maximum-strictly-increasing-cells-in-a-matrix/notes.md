## The task

From a cell you may jump to any cell in the same row or column with a strictly bigger value. Return the most cells you can
visit in one path (start anywhere).

## Background

**Build paths from small values up.** A path ending at a cell came from some smaller cell in the same row or column. So
handle cells from small to large and keep, for every row and every column, the longest path ending there so far. A cell's
best is `1 + max(best of its row, best of its column)`.

**Equal values must not chain.** Jumps need a strictly bigger value. So handle all cells of one value as a group: first
compute all their answers from the old row and column bests, then update the bests.

## Approaches

### 1. Handle cells from small to large values; a cell's best path is 1 + the best path ending anywhere in its row or column with a smaller value; keep the best per row and per column, updating them only after a whole group of equal values is done

**Complexity.** O(m · n · log(m · n)).

<!-- code: value_order_dp -->

## The general form

*Longest increasing path with jumps along rows and columns: DP in value order with a best per row and per column.*

- 2713 Maximum Strictly Increasing Cells in a Matrix.
- 329 Longest Increasing Path in a Matrix.

## Edge cases

- All values equal (1).

## Related problems

- 329.
