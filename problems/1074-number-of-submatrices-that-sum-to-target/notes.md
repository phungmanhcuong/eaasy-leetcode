## The task

Count the non-empty submatrices of a matrix whose elements sum to `target`.

## Background

**Reduce two dimensions to one.** A submatrix is a pair of rows (top, bottom) and a pair of columns (left,
right). Fix the **row pair**: the strip between them collapses into a one-dimensional array of **column
sums**, and submatrices of the strip correspond to subarrays of that array. Counting subarrays with a given
sum is problem 560:

```text
seen = {0: 1};  for x in column sums:  prefix += x;  count += seen[prefix − target];  seen[prefix] += 1
```

**Building the strips incrementally.** For a fixed `top`, extend `bottom` downwards and add the new row to
the column sums: each strip costs O(C) to update and O(C) to scan.

**Cost.** O(R² · C). If `R > C`, transpose the roles (enumerate column pairs) for O(C² · R): always
`min(R, C)² · max(R, C)`. For a 100 × 100 matrix: 5,050 strips of 100 columns each.

**Why not 2-D prefix sums alone.** With a full prefix table every submatrix sum is O(1), but there are
O(R² C²) submatrices: 2.5 · 10⁷ for 100 × 100, and no way to use hashing. The row-pair reduction saves a
factor of `C`.

**The same reduction** ("fix two rows, solve a 1-D problem on the columns") gives 363 (max sum of rectangle
no larger than K: ordered set on prefixes), 85 (maximal rectangle: histogram per row), 1504, and the
maximum-sum submatrix (Kadane per strip).

## Approaches

### 1. For every pair of rows compress the strip into column sums and count the subarrays with the target sum using a prefix map

**Complexity.** O(R² · C) time, O(C) space.

<!-- code: row_pairs_and_prefix_counts -->

## The general form

*Submatrix problems: enumerate pairs of rows, solve the 1-D version on column aggregates.*

- 1074 Number of Submatrices That Sum to Target (1-D: 560).
- 363 Max Sum of Rectangle No Larger Than K (1-D: best prefix ≥ a bound).
- 85 Maximal Rectangle (1-D: 84 on heights).
- 1504 Count Submatrices With All Ones.
- 304 Range Sum Query 2D - Immutable (prefix sums).

## Edge cases

- A single cell.
- All zeros with target 0 (every submatrix counts).
- Negative values and negative targets.
- One row or one column (plain 560).

## Related problems

- 560 Subarray Sum Equals K, 363, 85 Maximal Rectangle, 304.
