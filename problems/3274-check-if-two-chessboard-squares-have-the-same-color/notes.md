## The task

Do two chessboard squares (like `"a1"` and `"c3"`) have the same colour?

## Background

**Colours follow a checker pattern.** Moving one step in a row or column flips the colour. So the colour is the parity of (column + row).

## Approaches

### 1. A square's colour depends only on whether (column + row) is even or odd; compare that for the two squares

**Complexity.** O(1).

<!-- code: colour_parity -->

## The general form

*Checkerboard colour: parity of row + column.*

- 3274 Check if Two Chessboard Squares Have the Same Color.
- 1812 Determine Color of a Chessboard Square.

## Edge cases

- The same square (true).

## Related problems

- 1812.
