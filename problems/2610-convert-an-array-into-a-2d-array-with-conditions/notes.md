## The task

Put all the numbers into rows (rows may have different lengths) so that no row contains the same value twice. Use as few
rows as possible. Return any such arrangement.

## Background

**A value that appears `c` times needs `c` different rows.** So at least (largest count) rows are needed, and that many is
enough: put the first copy of each value in row 0, the second in row 1, and so on.

**Checking.** Any arrangement with the right number of rows is accepted.

## Approaches

### 1. A value that appears c times needs c different rows; put its i-th copy into row i; the number of rows is the largest count

**Complexity.** O(n).

<!-- code: deal_by_count -->

## The general form

*Split into groups without repeats: the most frequent value decides the number of groups.*

- 2610 Convert an Array Into a 2D Array With Conditions.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- All values different (one row).

## Related problems

- 1636.
