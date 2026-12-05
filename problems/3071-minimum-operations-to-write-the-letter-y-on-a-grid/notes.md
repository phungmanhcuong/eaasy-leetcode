## The task

A grid (odd size) holds 0, 1 and 2. The letter Y is the two diagonals from the top corners to the centre, plus the line from the centre
straight down. Make all Y cells one value and all other cells a different value, changing as few cells as possible.

## Background

**Only 6 choices.** Pick the Y value and the other value (different). For each choice, the changes are the Y cells without the Y value plus
the other cells without the other value. Count each value on and off the Y once, then try all 6 pairs.

## Approaches

### 1. Count each value (0, 1, 2) on the Y and off the Y; try every pair of different values for (Y, rest) and count the cells that must change

**Complexity.** O(n²).

<!-- code: try_pairs -->

## The general form

*Few possible colours: count per group, then try every colour assignment.*

- 3071 Minimum Operations to Write the Letter Y on a Grid.
- 1758 Minimum Changes To Make Alternating Binary String.

## Edge cases

- A 3 × 3 grid.

## Related problems

- 1758.
