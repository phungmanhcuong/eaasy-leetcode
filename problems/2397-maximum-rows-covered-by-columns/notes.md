## The task

Choose exactly `numSelect` columns of a 0/1 matrix. A row is *covered* if every 1 in it lies in a chosen column (a row
with no 1s is always covered). Return the most rows that can be covered.

## Background

**Few columns.** There are at most 12 columns, so at most C(12, 6) = 924 ways to choose them. Write each row's 1s as a
bitmask; a row is covered when its mask fits inside the chosen mask.

## Approaches

### 1. With at most 12 columns, try every set of exactly numSelect columns (as a bitmask); a row is covered when all its 1s are in the set; keep the best count

**Complexity.** O(2ⁿ · m).

<!-- code: column_masks -->

## The general form

*Few columns to choose: try every subset; rows become bitmasks.*

- 2397 Maximum Rows Covered by Columns.
- 1178 Number of Valid Words for Each Puzzle.

## Edge cases

- Rows with no 1s (always covered).

## Related problems

- 1178.
