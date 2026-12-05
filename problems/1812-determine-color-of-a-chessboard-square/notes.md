## The task

Is a chessboard square, like `"a1"`, white?

## Background

**Colours alternate in both directions.** `a1` is black. Moving one square in any direction changes the colour.
So the colour depends only on whether `column + row` is even (black) or odd (white).

## Approaches

### 1. Column letter and row number: the square is white when one is odd and the other even

**Complexity.** O(1).

<!-- code: parity -->

## The general form

*Checkerboard patterns: look at the parity of row + column.*

- 1812 Determine Color of a Chessboard Square.
- 1958 Check if Move is Legal.

## Edge cases

- The four corners.

## Related problems

- 1958.
