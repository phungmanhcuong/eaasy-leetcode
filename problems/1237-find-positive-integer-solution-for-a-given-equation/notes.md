## The task

A hidden function `f(x, y)` of positive integers is **strictly increasing in each argument**. Return all
pairs `(x, y)` with `1 ≤ x, y ≤ 1000` and `f(x, y) = z`, in any order.

## Background

**A monotone function is a sorted matrix.** Arrange the values `f(x, y)` in a table: rows increase to the
right, columns increase downwards. Finding all cells equal to `z` is the search in a row- and column-sorted
matrix (240), done with a **staircase walk** from a corner where one direction increases and the other
decreases:

```text
start at x = 1, y = 1000
f < z:  increase x        (all cells (x, y') with y' ≤ y are smaller: discard row x)
f > z:  decrease y        (all cells (x', y) with x' ≥ x are larger: discard column y)
f = z:  record; x += 1, y −= 1
```

Each step discards a whole row or column: at most 2000 calls.

**Alternative.** For each `x`, binary-search `y`: O(X log Y). The staircase is both simpler and faster.

**Testing a hidden API.** The test harness implements the nine functions of the original problem behind the
same interface.

## Approaches

### 1. Start at x = 1, y = 1000: if f is too small increase x, if too large decrease y

**Complexity.** O(X + Y) calls.

<!-- code: staircase -->

## The general form

*Search in a matrix sorted along rows and columns: staircase from a corner.*

- 1237 Find Positive Integer Solution for a Given Equation.
- 240 Search a 2D Matrix II.
- 1351 Count Negative Numbers in a Sorted Matrix.
- 378 Kth Smallest Element in a Sorted Matrix (counting with the same walk).
- 167 Two Sum II (the one-dimensional version).

## Edge cases

- No solution.
- Solutions at the bounds (`x = 1` or `y = 1`).
- Symmetric functions (pairs in both orders).

## Related problems

- 240, 167, 1351.
