## The task

Simulate one click in Minesweeper. The board holds `'M'` (hidden mine), `'E'` (hidden empty cell), `'B'`
(revealed blank), digits (revealed, with that many adjacent mines) and `'X'` (revealed mine). Clicking

- a mine turns it into `'X'`;
- an empty cell with adjacent mines shows the **count**;
- an empty cell with no adjacent mine becomes `'B'`, and all its hidden neighbours are revealed **recursively**.

Return the board after the click.

## Background

**A flood fill with a stopping rule.** The reveal spreads like the flood fill of problems 733 and 200, with two
differences:

1. **Eight neighbours**, not four: diagonals count, both for counting mines and for spreading.
2. **Not every reached cell spreads further.** A cell that has mines around it becomes a number and is a
   **boundary** of the fill; only blank cells pass the reveal on. So for each cell the order is: *count the
   adjacent mines first, then decide.*

**No separate visited set is needed.** Revealing a cell changes its character from `'E'` to something else, and
the traversal only enters `'E'` cells: the board is its own record. In the BFS version, mark a cell when it is
**enqueued** (not when it is processed), otherwise the same cell is added to the queue many times by its
neighbours.

**Mines are never revealed by the spread:** blank cells have no adjacent mines by definition, and numbered
cells stop the spread, so the fill cannot reach a mine.

**Neighbour loops.** Two nested loops over `−1 … 1` (skipping the cell itself, or letting the `'E'` test skip
it) are less error-prone than a hand-written list of eight offsets.

DFS can recurse as deep as the number of cells (2500 here); BFS avoids deep recursion.

## Approaches

### 1. Depth-first reveal: a cell with adjacent mines shows the count and stops the spread

**Complexity.** Each cell is revealed once and looks at 8 neighbours: O(m·n) time, O(m·n) recursion in the
worst case.

**Choose it when** asked this question.

<!-- code: dfs_reveal -->

### 2. The same reveal with a queue

**Complexity.** O(m·n) time and space, no recursion.

**Choose it when** the board may be large.

<!-- code: bfs_reveal -->

## The general form

*Flood fill with a rule for where the spread stops:*

- 733 Flood Fill, 200 Number of Islands (stop at a different colour / water).
- 529 Minesweeper (stop at cells adjacent to mines; 8 directions).
- 130 Surrounded Regions (fill from the border, then flip the rest).
- 1034 Coloring A Border (recolour only the boundary of the region).
- 289 Game of Life (8 neighbours, simultaneous update instead of a spread).

## Edge cases

- Clicking a mine (only that cell changes).
- Clicking a cell that touches a mine (only that cell changes, to a digit).
- A board without mines (everything becomes `'B'`).
- Mines that wall off part of the board.

## Related problems

- 733 Flood Fill, 200 Number of Islands, 130 Surrounded Regions, 289 Game of Life.
