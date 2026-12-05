## The task

Return the largest side length of a square inside a matrix of non-negative numbers whose sum is at most
`threshold` (0 if no such square exists).

## Background

**2D prefix sums.** Let `pre[r][c]` be the sum of the rectangle from the top-left corner to `(r, c)`. Then
the sum of any square (or rectangle) takes four lookups:

```text
sum = pre[r][c] − pre[r−k][c] − pre[r][c−k] + pre[r−k][c−k]
```

**Only try to beat the best.** As we scan the bottom-right corners, the answer can only grow by one at a
time: if a square of side `best + 1` fits at this corner, the answer increases. There is never a reason to
test a smaller square. So each corner does one O(1) test: O(m · n) total.

(Why can't it jump by two? A square of side `best + 2` with sum ≤ threshold contains a smaller square of
side `best + 1` ending at an earlier corner, and since all numbers are non-negative, that smaller square also
fits. It would have raised `best` already.)

**Alternative.** Binary search the side length and check all squares of that size: O(m · n · log).

**Related:** 304 (range sum 2D), 221 (maximal square), 1277, 1314 (matrix block sum).

## Approaches

### 1. 2D prefix sums give any square's sum in O(1); for each bottom-right corner only test a square one larger than the best so far

**Complexity.** O(m · n) time and space.

<!-- code: prefix_sums_grow_best -->

## The general form

*Rectangle sums in O(1) with 2D prefix sums.*

- 1292 Maximum Side Length of a Square with Sum Less than or Equal to Threshold.
- 304 Range Sum Query 2D - Immutable.
- 1314 Matrix Block Sum.
- 221 Maximal Square.

## Edge cases

- No square fits (0).
- The whole matrix fits.
- A single row.
- All zeros with threshold 0.

## Related problems

- 304, 1314, 221.
