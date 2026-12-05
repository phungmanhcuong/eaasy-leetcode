## The task

Place `k` identical pieces on an `m × n` grid, one per cell. For each arrangement, add up the Manhattan distances between every pair of pieces.
Return the total over all arrangements, modulo 10⁹ + 7.

## Background

**Count by pairs of cells.** Pick any two cells. They are both used in `C(mn − 2, k − 2)` arrangements (choose the other `k − 2` pieces). So the
answer is that count times the sum of distances over all pairs of cells.

**Sum of distances over all pairs of cells.** Split the distance into the row part and the column part.

- Rows: two rows `d` apart occur `m − d` times, and each pair of rows has `n · n` pairs of cells. So the row part is `n² · Σ d (m − d)`.
- Columns: the same with `m` and `n` swapped.

## Approaches

### 1. Each pair of cells is in C(mn - 2, k - 2) arrangements; so the answer is that count times the sum of distances over all pairs of cells, and the row and column parts of that sum have simple formulas

**Complexity.** O(m + n + mn) (the factorials).

<!-- code: pairs_times_placements -->

## The general form

*Sum of a pair score over all arrangements: count how many arrangements contain each pair, then add up pair by pair.*

- 3426 Manhattan Distances of All Arrangements of Pieces.
- 1131 Maximum of Absolute Value Expression.

## Edge cases

- `k = 2` (every pair counted once).

## Related problems

- 1131.
