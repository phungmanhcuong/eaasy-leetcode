## The task

Player 1 walks from the top-left to the bottom-right (right or down). Player 2 walks from the bottom-left to the top-right (right or up). Choose both
paths to make the sum of the cells they share as large as possible.

## Background

**The overlap is one straight piece.** Player 1's row only grows and player 2's row only shrinks as they move right. So shared cells in different
columns must all be in one row. Shared cells in one column are also possible: player 1 walks down it while player 2 walks up it. They cannot mix, so
the overlap is either part of a row or part of a column, with no gaps.

**Which pieces are possible?** The paths always meet at least once.

- A piece of 2 or more cells can always be arranged: each player leaves and joins the piece from a direction the other does not use.
- A single cell needs one player to pass straight down/up through it and the other straight across, so it must be away from the border.

So the answer is the best of: a run of at least 2 cells in a row, a run of at least 2 cells in a column, and a single inner cell. Kadane's method with
a "length at least 2" version finds the best runs.

## Approaches

### 1. The two paths can only overlap in one straight piece: part of a row (both move right) or part of a column (one goes down while the other goes up); any such piece of 2 or more cells can be arranged, and a single cell only away from the border; so take the best row or column run of length at least 2 (Kadane) and the best inner cell

**Complexity.** O(m · n).

<!-- code: segments_and_cells -->

## The general form

*Two monotone paths: work out what shape their overlap can take, then optimise over those shapes.*

- 3938 Maximum Path Intersection Sum in a Grid.
- 53 Maximum Subarray.

## Edge cases

- A 2 × 2 grid (no inner cell; the overlap must be 2 cells).
- All values negative (the overlap still cannot be empty).

## Related problems

- 53, 741.
