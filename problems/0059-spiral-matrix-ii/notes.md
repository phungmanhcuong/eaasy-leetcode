## The task

Fill an n × n matrix with the numbers 1 … n² in spiral order (clockwise from the top-left corner) and return it.

## Background

This is [problem 54](../0054-spiral-matrix/README.md) in the writing direction: the same walk, with "write the
next number" in place of "read the cell". Both bookkeeping schemes from there apply. Two things are simpler here:

- **The grid is square.** Rows and columns are used up at the same time, so the shrinking-boundary loop needs no
  inner tests for a leftover single row or column: for odd `n` the last round's first loop writes the centre
  cell and the other three loops are empty.
- **The grid can be its own "visited" record.** All written values are positive, so 0 means "not filled yet". A
  walker can then simply go straight and **turn right when blocked** by a wall or by a filled cell, with no
  boundaries and no run lengths. This is the most general walking scheme: it works for any region shape.

## Approaches

### 1. Four boundaries that move inwards

**Complexity.** Every cell is written once: O(n²). Extra space O(1).

**Choose it when** asked this question.

<!-- code: shrink_boundaries -->

### 2. Walk and turn right when the next cell is taken

Keep a position and a direction. After writing a cell, look at the next cell in the current direction; if it is
outside or already filled, turn right.

**Complexity.** O(n²), with one bounds test per cell.

**Choose it when** the region is irregular or you want one loop that mirrors the description "walk in a spiral".
The same code solves 54 with a separate visited marker, and 2326 Spiral Matrix IV (values from a linked list).

<!-- code: turn_when_blocked -->

## The general form

See problem 54. The "turn when blocked" walker is the grid version of a right-hand wall follower; the direction
array and `d = (d + 1) % 4` appear in 874 Walking Robot Simulation, 489 Robot Room Cleaner and 1041 Robot Bounded
in Circle.

## Edge cases

- n = 1.
- Odd n: the centre cell is written last.

## Related problems

- 54 Spiral Matrix, 885 Spiral Matrix III, 2326 Spiral Matrix IV, 48 Rotate Image.
