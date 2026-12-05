## The task

Return the fewest queen moves from `source` to `target` on an empty 8 × 8 board.

## Background

**Three answers.** 0 if it is the same square; 1 if they share a row, a column or a diagonal; otherwise 2 (move along the row to the target's column,
then along that column).

## Approaches

### 1. 0 moves if already there; 1 if they share a row, column or diagonal; otherwise 2 (a queen can always reach any square in two moves on an empty board)

**Complexity.** O(1).

<!-- code: zero_one_two -->

## The general form

*Chess piece distances: a few direct cases.*

- 4061 Minimum Queen Moves to Reach Target.
- 4034 Minimum Bishop Moves to Reach Target.

## Edge cases

- Same square (0).

## Related problems

- 4034, 3001.
