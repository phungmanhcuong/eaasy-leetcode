## The task

For each cell, count the different values on its diagonal above-left of it and the different values below-right of it.
Return the absolute difference of the two counts for every cell.

## Background

**The grid is small** (at most 50 × 50), so walk the diagonal from each cell in both directions and count with sets.

## Approaches

### 1. For each cell, collect the different values above-left of it on its diagonal and below-right of it, and write the absolute difference of the two counts

**Complexity.** O(m · n · min(m, n)).

<!-- code: diagonal_sets -->

## The general form

*Diagonal walks: step both coordinates together.*

- 2711 Difference of Number of Distinct Values on Diagonals.
- 1329 Sort the Matrix Diagonally.

## Edge cases

- Cells in the first row or column (nothing above-left).

## Related problems

- 1329.
