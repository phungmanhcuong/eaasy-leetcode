## The task

In an m × n matrix every row is sorted and the first value of each row is larger than the last value of the row
before. Decide whether a target is present, in O(log(m · n)).

## Background

**The matrix is one sorted array, folded.** The two conditions together say: read row after row, the values are
in ascending order. Position `p` in that reading order lives at

```text
row = p / n,   column = p % n          (n = number of columns)
```

so ordinary binary search runs on the *virtual* array of length `m · n`, translating each midpoint to
coordinates. Nothing is copied. Mapping a 1-D index to 2-D coordinates and back (`p = row · n + column`) is the
same arithmetic that locates the Sudoku box in problem 36.

**A weaker property, a different algorithm.** If rows and columns are each sorted but rows do not chain (problem
240), the matrix is no longer one sorted array. Then the **staircase** walk applies: start at the top-right
corner. That cell is the largest of its row and the smallest of its column, so one comparison removes a whole
row or a whole column. It also works here, at O(m + n).

## Approaches

### 1. Binary search on the matrix read as one sorted array

**Complexity.** O(log(m·n)) time, O(1) space.

**Choose it when** asked this question; it meets the required bound.

> [!NOTE]
> An equivalent form is two binary searches: first for the row (the last row whose first value is ≤ target), then
> inside that row. Same bound, more code, and it stays correct if rows have different lengths.

<!-- code: flattened_binary_search -->

### 2. Staircase walk from the top-right corner

**Why a corner.** From the top-left, both neighbours are larger; from the bottom-right, both are smaller: no
decision is possible. The top-right and bottom-left corners are the two places where one direction means "larger"
and the other "smaller".

**Complexity.** At most `m + n` steps: O(m + n) time, O(1) space. Slower than required here, but it is the
solution of 240.

**Choose it when** only "rows sorted and columns sorted" is guaranteed.

<!-- code: staircase -->

## The general form

*Search a 2-D structure with order properties:*

| Structure | Method |
|---|---|
| rows chained into one sorted sequence (74) | binary search on the flattened index |
| rows sorted and columns sorted (240) | staircase from a corner, O(m + n) |
| the same, asking for the k-th smallest (378) | binary search on the **value**, counting with a staircase |
| rows sorted, count negatives (1351) | staircase |

## Edge cases

- A 1 × 1 matrix; a single row; a single column.
- A target between the end of one row and the start of the next.
- Targets smaller or larger than everything.

## Related problems

- 240 Search a 2D Matrix II, 378 Kth Smallest Element in a Sorted Matrix, 704 Binary Search, 35 Search Insert
  Position.
