## The task

A 3 × 3 grid has black and white cells. Can you change at most one cell to get a 2 × 2 square of one colour?

## Background

**Check the four 2 × 2 squares.** A square needs at most one change if 3 or 4 of its cells already share a colour. Only a 2-and-2 split
needs two changes.

## Approaches

### 1. Look at the four 2x2 squares; one change makes a square one colour unless it has exactly 2 of each colour

**Complexity.** O(1).

<!-- code: four_squares -->

## The general form

*Tiny grids: check every window directly.*

- 3127 Make a Square with the Same Color.
- 2133 Check if Every Row and Column Contains All Numbers.

## Edge cases

- A square already one colour.

## Related problems

- 2133.
