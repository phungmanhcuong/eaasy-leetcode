## The task

Each row of a matrix has its soldiers (1s) at the front and civilians (0s) after them. A row is weaker than
another if it has fewer soldiers, or the same number but a smaller index. Return the indices of the `k`
weakest rows, weakest first.

## Background

**Count the soldiers fast.** Because every row is `1 1 … 1 0 0 … 0`, the number of soldiers is the position
of the first 0: binary search finds it in O(log n).

**Sort the rows by `(soldiers, index)`** and take the first `k`. (A heap of size `k` also works.)

**Related:** 1351 (count negatives in a sorted matrix), 215 (k-th largest), 973 (k closest points).

## Approaches

### 1. Count the soldiers in each row (binary search for the first 0) and sort rows by (soldiers, index)

**Complexity.** O(m log n + m log m).

<!-- code: count_and_sort -->

## The general form

*Top-k by a computed key with a tie-break.*

- 1337 The K Weakest Rows in a Matrix.
- 973 K Closest Points to Origin.
- 1351 Count Negative Numbers in a Sorted Matrix.

## Edge cases

- Rows with the same number of soldiers (smaller index first).
- Rows with no soldiers or all soldiers.

## Related problems

- 973, 1351.
