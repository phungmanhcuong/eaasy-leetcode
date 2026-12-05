## The task

Design a grid with two operations: set every cell of a rectangle to a value, and read one cell.

## Background

**Two simple choices.**

- **Write every cell** on each update: the update costs (rectangle size), reading costs O(1).
- **Only remember the updates** (this solution): the update costs O(1); to read a cell, look through the
  updates from newest to oldest and return the first one that covers the cell; if none does, return the
  original value.

The second is better when there are many big updates and few reads. Both are fine for the limits here (at
most 500 operations on a 100 × 100 grid).

## Approaches

### 1. Do not change the grid; keep a list of updates and, when reading a cell, use the newest update that covers it

**Complexity.** O(1) per update, O(number of updates) per read.

<!-- code: update_log -->

## The general form

*Postpone the work: store changes, apply them only when a value is read.*

- 1476 Subrectangle Queries.
- 1381 Design a Stack With Increment Operation.

## Edge cases

- Overlapping updates (the newest wins).
- Reading a cell no update touched.

## Related problems

- 1381.
