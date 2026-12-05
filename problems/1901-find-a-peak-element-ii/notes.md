## The task

No two neighbouring cells are equal. Find any *peak*: a cell bigger than its up, down, left and right neighbours
(outside the grid counts as −1). The solution should be faster than checking every cell.

## Background

**Binary search on columns.** Take the middle column and its largest value: it already beats its up and down
neighbours. If its left neighbour is bigger, then the left half must contain a peak (keep climbing to bigger values
and you can never cross back over this column, because this column's maximum is smaller). Same for the right.
Otherwise, this cell is a peak.

This is the 2-D version of [problem 162](../0162-find-peak-element/README.md).

**Checking.** Any peak is accepted.

## Approaches

### 1. Binary search the column: take the largest value in the middle column; if a neighbour to the left or right is bigger, a peak exists on that side; otherwise this cell is a peak

**Complexity.** O(m log n).

<!-- code: column_binary_search -->

## The general form

See [problem 162](../0162-find-peak-element/README.md): "go toward the bigger neighbour" lets binary search find a
peak.

- 1901 Find a Peak Element II.
- 162 Find Peak Element.

## Edge cases

- One row or one column.
- A single cell.

## Related problems

- 162.
