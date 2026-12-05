## The task

An `n × n` grid is all ones except for the cells listed in `mines`, which are zeros. A *plus sign of order k*
is a centre cell with four arms of length `k − 1` (up, down, left, right), all ones. Return the largest order
present (0 if there is no one at all).

## Background

**The order at a cell is limited by its shortest arm.**

```text
order(r, c) = min(up, down, left, right)
```

where each term is the number of **consecutive ones ending at `(r, c)`** coming from that direction (counting
the cell itself). A mine gives 0 in all four.

**Each direction is a one-line DP.** The run of ones ending at a cell from the left is

```text
left(r, c) = 0 if the cell is a mine, else left(r, c − 1) + 1
```

and similarly for the other three directions with the scan reversed or along columns. Four sweeps over the
grid, O(n²) in total, instead of O(n) work per cell.

**Folding the four results into one table.** Initialise `arm[r][c] = n` (or 0 for mines) and take the minimum
with each direction's run as it is computed: no need to store four tables. The compact loop in the code runs
all four sweeps for row `i` / column `i` at once using a forward index `j` and a backward index `k`.

**The direct method** expands a plus from each cell layer by layer: O(n) per cell, O(n³) overall: 1.25 · 10⁸
steps for n = 500, too slow in Python, fine as a reference.

**The pattern: precompute directional runs.** Whenever a shape is built from straight arms or sides, the
lengths of runs in each direction turn shape queries into `min` / lookup operations: 221 (maximal square),
1139 (largest 1-bordered square), 85 (maximal rectangle via heights), 2088 (pyramids).

## Approaches

### 1. For every cell compute the run of ones in each of the four directions; the plus order is the minimum

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: four_direction_runs -->

### 2. From every cell grow the plus one layer at a time

**Complexity.** O(n³) time (marked slow).

**Choose it when** a reference is needed.

<!-- code: expand_from_each_cell -->

## The general form

*Shapes in a binary grid from per-direction run lengths:*

| Problem | Runs used | Combination |
|---|---|---|
| 764 Largest Plus Sign | four directions | min of the four |
| 221 Maximal Square | (DP on the square's corner) | min of three neighbours + 1 |
| 1139 Largest 1-Bordered Square | right and down | check two corners per size |
| 85 Maximal Rectangle | up (heights) | histogram per row (84) |
| 1504 Count Submatrices With All Ones | left | min along a column |

## Edge cases

- Every cell mined (0).
- No mines (the centre gives ⌈n/2⌉).
- A mine at the centre of the largest candidate.
- n = 1.

## Related problems

- 221 Maximal Square, 1139 Largest 1-Bordered Square, 85 Maximal Rectangle.
