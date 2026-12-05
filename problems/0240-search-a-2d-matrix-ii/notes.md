## The task

In an m × n matrix every row is sorted left to right and every column is sorted top to bottom. Decide whether a
target value is present.

## Background

**Weaker order than problem 74.** There, each row started above the end of the previous one, so the matrix was a
single sorted sequence and one binary search sufficed. Here rows and columns are sorted separately: `[[1, 10],
[2, 11]]` is valid, and the values of a row do not bound the next row. No single ordering of all cells exists,
so a different elimination argument is needed.

**The staircase: start where one comparison rules out a line.** Look at the **top-right** cell. It is the
largest value of its row and the smallest of its column. Compare it with the target:

- cell > target: every cell below it in the column is larger still. **The whole column is eliminated.**
- cell < target: every cell to its left in the row is smaller still. **The whole row is eliminated.**

Either way the remaining candidates form a smaller matrix whose top-right corner is the next cell to inspect.
Each step removes a row or a column: at most `m + n` steps.

**Why that corner.** At the top-left, both neighbours are larger; at the bottom-right, both are smaller: a
comparison gives no direction. The top-right and bottom-left corners are the two places where moving one way
increases and moving the other way decreases, which is exactly what a search needs. (The idea was introduced as
the second approach of problem 74.)

**Is O(m + n) the best possible?** For a square matrix, yes: the n cells on the anti-diagonal can be chosen
independently of each other (subject to the order constraints), so any algorithm must look at about n of them
in the worst case. Binary search in each row costs O(m log n), which is better only when the matrix is very
wide and flat.

## Approaches

### 1. Staircase walk from the top-right corner

**Complexity.** O(m + n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: staircase -->

### 2. Binary search in every row that can contain the target

Rows whose first value exceeds the target (and all rows after them) and rows whose last value is below it are
skipped.

**Complexity.** O(m log n) worst case.

**Choose it when** `m` is much smaller than `n`; otherwise it is the baseline.

<!-- code: binary_search_rows -->

## The general form

See the table in [problem 74](../0074-search-a-2d-matrix/README.md). The staircase also **counts**: the number of
cells `≤ x` in such a matrix is found with one staircase walk in O(m + n), which is the test used inside the
binary search on values for 378 Kth Smallest Element in a Sorted Matrix and 668 Kth Smallest Number in
Multiplication Table; 1351 Count Negative Numbers in a Sorted Matrix is the same walk.

## Edge cases

- A single row or a single column.
- The target at one of the four corners.
- A target below the smallest or above the largest value.
- Rows that do not chain (the property that separates this problem from 74).

## Related problems

- 74 Search a 2D Matrix, 378 Kth Smallest Element in a Sorted Matrix, 1351 Count Negative Numbers in a Sorted
  Matrix, 167 Two Sum II.
