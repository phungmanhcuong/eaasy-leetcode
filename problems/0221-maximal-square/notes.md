## The task

In a grid of `'0'` and `'1'`, find the largest **square** that contains only `'1'`s and return its area.

## Background

**"Largest shape ending here."** As in problem 53 (best subarray ending at an index), the trick is to index the
candidates by a corner. Let `side[r][c]` be the side length of the largest all-ones square whose **bottom-right
corner** is the cell `(r, c)`. If the cell is `'0'` the value is 0. Otherwise:

```text
side[r][c] = 1 + min( side[r-1][c],  side[r][c-1],  side[r-1][c-1] )
```

**Why the minimum of three.** A square of side `k` with its corner at `(r, c)` consists of the cell itself and
three overlapping squares of side `k − 1`: one ending just above, one just to the left, one diagonally
up-left. All three must exist, so `k − 1` cannot exceed any of the three values: `k ≤ 1 + min(…)`. Conversely,
if all three are at least `k − 1`, their union together with the corner cell covers the whole `k × k` square.
So the formula is exact.

```text
1 1 1        side:  1 1 1
1 1 1               1 2 2
1 1 1               1 2 3       the 3 needs a 2 above, a 2 to the left and a 2 on the diagonal
```

The answer is the largest value in the table, squared. A row depends only on the previous row and its own left
part; one array plus the saved diagonal value is enough (the rolling trick of problem 72).

**Squares are easier than rectangles.** For rectangles (problem 85) a cell would need a whole set of
(width, height) pairs; a square is described by one number, which is why this DP exists and why problem 85
needed histograms and a monotonic stack.

**A second tool: two-dimensional prefix sums.** With `sum[r][c]` = number of ones in the top-left `r × c` block,
the number of ones in any axis-parallel rectangle is four lookups (inclusion-exclusion). "Does an all-ones
square of side `s` exist?" is then an O(m·n) scan, and it is monotone in `s` (a larger square contains smaller
ones), so the best `s` is found by binary search on the answer (problem 69).

## Approaches

### 1. Side of the largest square ending at each cell

**Complexity.** O(m·n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp -->

### 2. Prefix sums: test a square in O(1), binary search the side

**Complexity.** O(m·n) to build, O(m·n) per test, log(min(m, n)) tests.

**Choose it when** the same grid must answer other region-sum questions too; the prefix table is the reusable
part (304 Range Sum Query 2D).

<!-- code: prefix_sums_binary_search -->

## The general form

See the table in [problem 85](../0085-maximal-rectangle/README.md) for shapes of ones in a binary grid. The
square recurrence also **counts**: `side[r][c]` is the number of all-ones squares with their bottom-right corner
at `(r, c)` (one for each side length 1 … side), so summing the table solves 1277 Count Square Submatrices with
All Ones. Variants: 1292 Maximum Side Length of a Square with Sum at Most Threshold (prefix sums + binary search),
764 Largest Plus Sign (four directional run lengths, take the minimum).

## Edge cases

- No `'1'` at all (0); a single cell.
- One row or one column (the answer is at most 1).
- Rectangular blocks of ones that are not square.
- A single `'0'` inside a large block.

## Related problems

- 85 Maximal Rectangle, 1277 Count Square Submatrices with All Ones, 304 Range Sum Query 2D - Immutable,
  764 Largest Plus Sign.
