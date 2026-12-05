## The task

Cover every 1 in the grid with 3 non-overlapping rectangles (each with area at least 1). Return the smallest total area.

## Background

**Three rectangles can always be separated by straight cuts**, in one of 6 shapes:

- three strips across, or three strips down;
- one cut across, then a cut down in the top part or in the bottom part;
- one cut down, then a cut across in the left part or in the right part.

**Try every shape and cut position.** Each part's cost is the bounding box of its 1s (from
[problem 3195](../3195-find-the-minimum-area-to-cover-all-ones-i/README.md)). The grid is at most 30 × 30, so this is fast enough.

**Empty parts.** A part with no 1s costs 0 here. That is safe: the grid has at least three 1s, and any rectangle holding two 1s can be cut
into two smaller ones without adding area.

## Approaches

### 1. Three non-overlapping rectangles can always be separated by straight cuts in one of 6 shapes (three strips across, three strips down, or one cut and then a cut of one side); try every cut position for every shape and add the bounding boxes of the 1s in each part

**Complexity.** About O((m + n) · m · n · m · n), fine for a 30 × 30 grid.

<!-- code: six_shapes -->

## The general form

*Split a grid into k rectangles: list the few cut shapes, try every cut position.*

- 3197 Find the Minimum Area to Cover All Ones II.
- 3195 Find the Minimum Area to Cover All Ones I.

## Edge cases

- All 1s in one row.

## Related problems

- 3195.
