## The task

On an `n × n` grid (`n` up to 10⁹) some lamps are on. A lamp lights its whole row, column and both diagonals.
For each query `[r, c]`: report whether the cell is lit, then switch off every lamp in the 3 × 3 block
around it.

## Background

**The grid cannot be stored; the lines can be counted.** A cell is lit iff at least one lamp shares one of
its four lines. Each line has a simple key:

| Line | Key |
|---|---|
| row | `r` |
| column | `c` |
| diagonal (↘) | `r − c` |
| anti-diagonal (↙) | `r + c` |

Keep four hash maps `key → number of lamps on that line`, plus a hash set of the lamps that are on.

- **Query:** lit iff any of the four counters of the cell is positive: O(1).
- **Switch off:** for each of the 9 cells of the block that holds a lamp, remove it from the set and
  decrement its four counters: O(9).

**Duplicates in the input.** The same lamp may appear twice; it is one lamp. Insert into the set first and
count only new lamps, otherwise a counter would stay positive after the lamp is switched off.

**The diagonal keys `r − c` and `r + c`** are the same device as in N-Queens (51 / 52: occupied columns and
diagonals), 498 / 1424 (diagonal traversal: group by `r + c`), 1329 (sort the matrix diagonally: group by
`r − c`).

## Approaches

### 1. Count the lamps on every row, column, diagonal and anti-diagonal; a query reads four counters, then switches off the lamps in its 3 x 3 block

**Complexity.** O(lamps + queries) time, O(lamps) space.

<!-- code: line_counters -->

## The general form

*Queries about rows, columns and diagonals of a huge grid: counters keyed by the line.*

- 1001 Grid Illumination.
- 51 N-Queens, 52 N-Queens II (lines under attack).
- 348 Design Tic-Tac-Toe (counters per row / column / diagonal).
- 1329 Sort the Matrix Diagonally, 498 Diagonal Traverse.
- 2257 Count Unguarded Cells in the Grid.

## Edge cases

- A lamp listed twice.
- Queries repeated on the same cell (the second may be dark).
- Blocks reaching outside the grid.
- A lamp lighting the cell from far away, outside the block (it stays on).

## Related problems

- 51 N-Queens, 348 Design Tic-Tac-Toe, 1329.
