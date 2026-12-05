## The task

In a binary grid, find the largest **square** whose four **border** lines consist only of 1s (the interior
may contain anything). Return its area (number of cells), or 0.

## Background

**Answer "is this segment all ones?" in O(1).** Precompute two tables:

```text
left[r][c] = number of consecutive 1s ending at (r, c) going left
up[r][c]   = number of consecutive 1s ending at (r, c) going up
```

A horizontal segment of length `s` ending at `(r, c)` is all ones iff `left[r][c] ≥ s`; similarly for
vertical segments with `up`.

**Enumerate the bottom-right corner and the side.** For corner `(r, c)` and side `s`:

```text
bottom side:  left[r][c] ≥ s            right side:  up[r][c] ≥ s
top side:     left[r − s + 1][c] ≥ s    left side:   up[r][c − s + 1] ≥ s
```

The first two bound `s` by `min(left[r][c], up[r][c])`; try sides from that bound downwards and stop at the
first success. Sides not larger than the best found so far can be skipped.

**Cost.** O(R · C · min(R, C)): 10⁶ for a 100 × 100 grid.

**Compare with 221 (maximal square, filled).** There the square must be full of 1s and a single DP value
per cell suffices (`1 + min` of three neighbours). Here only the border matters, so the interior cannot be
summarised by a "largest square ending here" recurrence; the run tables plus enumeration are the right
tool.

**Run-length tables in grids** also solve 85 (maximal rectangle: heights = `up`), 1504 (count submatrices
of ones), 764 (largest plus sign: four directions), 1277.

## Approaches

### 1. Precompute, for every cell, the run of ones ending there to the left and upwards; test each cell as the bottom-right corner

**Complexity.** O(R · C · min(R, C)) time, O(R · C) space.

<!-- code: runs_left_and_up -->

## The general form

*Shapes in a binary grid from directional run lengths:*

- 1139 Largest 1-Bordered Square (border only).
- 221 Maximal Square (filled: `1 + min` of three neighbours).
- 764 Largest Plus Sign (four arms).
- 85 Maximal Rectangle, 1504 Count Submatrices With All Ones.
- 1277 Count Square Submatrices with All Ones.

## Edge cases

- No 1 at all (0).
- A single 1 (1).
- A border with one missing cell.
- A large bordered square with zeros inside.

## Related problems

- 221 Maximal Square, 764 Largest Plus Sign, 85.
