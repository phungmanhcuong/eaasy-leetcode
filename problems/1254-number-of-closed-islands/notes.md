## The task

In this grid **0 is land and 1 is water**. A *closed island* is a group of land cells (connected up, down,
left, right) that is completely surrounded by water, so it does not touch the edge of the grid. Count the
closed islands.

## Background

**An island is closed exactly when none of its cells is on the border.**

**Two passes.**

1. **Remove the open islands.** Start a flood fill from every land cell on the border and turn its whole
   island into water. None of these islands can be closed.
2. **Count what is left.** Every remaining island is closed. Count them with the usual "find land, flood
   fill it, add one" loop.

**Why not check each island for border cells while filling it?** That works too, but you must finish
filling the island even after finding a border cell. Otherwise the rest of that island is counted later as
a new island. Removing the border islands first avoids this trap.

**Watch the colours.** Here 0 means land, the opposite of most island problems.

**Related:** [1020](../1020-number-of-enclaves/README.md) (count the closed land cells instead of islands),
130 (surrounded regions), 200 (number of islands).

## Approaches

### 1. First flood-fill (and sink) all land connected to the border, then count the remaining land islands

**Complexity.** O(rows · cols) time and space.

<!-- code: sink_border_then_count -->

## The general form

See [problem 1020](../1020-number-of-enclaves/README.md): regions that do or do not reach the border.

- 1254 Number of Closed Islands (count islands).
- 1020 Number of Enclaves (count cells).
- 130 Surrounded Regions.
- 200 Number of Islands.

## Edge cases

- No land at all.
- Every island touches the border (0).
- Islands that touch only diagonally (separate islands).
- An island that reaches the border through a thin path.

## Related problems

- 1020, 130, 200.
