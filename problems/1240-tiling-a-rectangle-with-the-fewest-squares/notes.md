## The task

Return the minimum number of integer-sided squares that tile an `n × m` rectangle (`n, m ≤ 13`).

## Background

**The obvious DP is wrong.** Cutting the rectangle by a straight line into two rectangles and recursing (or
"largest square first, then the rest") gives correct answers for most sizes but **not all**: `11 × 13`
needs 6 squares, while every guillotine (straight-cut) tiling needs 8. Optimal tilings can be "pinwheels"
that no straight cut separates.

**Exact search on a skyline.** Fill the rectangle from the bottom up. The filled region is always described
by a **height per column**. The lowest, leftmost unfilled cell must be covered by the bottom-left corner of
some square (every square's corner has to go somewhere, and this cell has nothing below or to the left of
it). Its size is limited by the flat stretch of equal heights to the right and by the remaining height:

```text
low   = leftmost column with minimal height
width = length of the run of columns with that same height, starting at low
try size = min(width, n − height) … 1 (largest first): raise those columns by size, recurse, undo
```

**Branch and bound.** Keep the best count found; abandon any branch whose count already reaches it.
Starting with large squares finds a good bound quickly, which makes the pruning effective.

**Cost.** Exponential in theory; well under a second for every size up to 13 × 13.

**General lesson.** When a natural recursive decomposition (straight cuts) does not capture all solutions,
search on a canonical "frontier" (here the skyline with the lowest-leftmost rule) that does: the same idea
as exact cover / Dancing Links (37 sudoku) and polyomino tiling.

## Approaches

### 1. Fill the lowest, leftmost free cell with a square of every possible size (largest first), pruning when the count reaches the best known

**Complexity.** Exponential; fast for the given limits.

<!-- code: skyline_backtracking -->

## The general form

*Exact tiling / packing problems: backtracking over a canonical next position with bounds.*

- 1240 Tiling a Rectangle with the Fewest Squares.
- 37 Sudoku Solver, 51 N-Queens.
- 473 Matchsticks to Square, 698 Partition to K Equal Sum Subsets.
- 790 Domino and Tromino Tiling (counting: DP over the profile).

## Edge cases

- A square rectangle (1).
- One row or column (`max(n, m)` unit squares).
- `11 × 13` (non-guillotine optimum).

## Related problems

- 473, 698, 37 Sudoku Solver.
