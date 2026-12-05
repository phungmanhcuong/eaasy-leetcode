## The task

A snake starts in cell 0 of an `n × n` grid (cells are numbered row by row). Follow the moves and return its final cell number.

## Background

**Just follow the moves**, then turn (row, column) into `row · n + column`.

## Approaches

### 1. Track the row and column, move one step per command, and return row * n + column

**Complexity.** O(number of commands).

<!-- code: follow_commands -->

## The general form

*Simulate moves on a grid; convert between (row, column) and a cell number.*

- 3248 Snake in Matrix.
- 657 Robot Return to Origin.

## Edge cases

- No net movement (cell 0).

## Related problems

- 657.
