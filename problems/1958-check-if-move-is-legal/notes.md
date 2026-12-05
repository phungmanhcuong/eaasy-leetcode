## The task

On an 8 × 8 board, placing a piece of `color` at `(rMove, cMove)` is *legal* if it becomes an end of a *good
line*: a straight line (any of 8 directions) of at least 3 cells whose two ends are our colour and whose middle
cells are all the other colour. Is the move legal?

## Background

**Walk each direction.** From the move, step over cells of the other colour; the line is good if at least one was
passed and the next cell is our colour.

## Approaches

### 1. From the move, walk in each of 8 directions over the other colour; the move is legal if some direction then reaches our colour after at least one opposite cell

**Complexity.** O(8 · 8).

<!-- code: eight_directions -->

## The general form

*Board-game rules: walk each of the 8 directions.*

- 1958 Check if Move is Legal.
- 1812 Determine Color of a Chessboard Square.

## Edge cases

- Our colour right next to the move (no middle cell: not good).

## Related problems

- 1812.
