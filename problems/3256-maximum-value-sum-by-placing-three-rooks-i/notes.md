## The task

Place 3 rooks on a board so that no two share a row or a column. Return the largest sum of the cells they stand on.

## Background

**Few cells can matter.** Take the best answer. If one rook is not on one of the 3 best cells of its row, one of those 3 cells is free (the
other two rooks block at most 2 columns), so moving there is not worse. The same holds for columns. So keep only the 3 best cells of every
row, and of those the 3 best of every column.

**A short search.** Sort what is left from best to worst. With at most 3 candidates per row and per column, any cell conflicts with at most
about 12 others. So:

- the biggest rook is among the first 13 cells;
- the middle rook is among the first 7 cells that fit with it;
- the third rook is simply the first cell that fits with both.

## Approaches

### 1. Only the 3 best cells of each row can be used, and of those only the 3 best of each column (otherwise a better unblocked cell exists); sort what is left; the best triple uses one of the first few cells, so a short search with early stops finds it

**Complexity.** O(m · n · log(m · n)).

<!-- code: top_candidates -->

## The general form

*Pick k items with "no shared row or column": keep only the top k per row and per column, then search a few candidates.*

- 3256 Maximum Value Sum by Placing Three Rooks I.
- 3257 Maximum Value Sum by Placing Three Rooks II.

## Edge cases

- Negative values everywhere.

## Related problems

- 3257.
