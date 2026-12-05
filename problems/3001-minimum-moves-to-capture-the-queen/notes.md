## The task

On a chessboard there is a white rook, a white bishop and a black queen (the queen does not move). Return the fewest moves to capture
the queen.

## Background

**Never more than 2.** The rook can always move to the queen's row, then to the queen (or step around a blocking bishop the same way).

**When is it 1?**

- The rook is on the queen's row or column, and the bishop is not standing between them.
- The bishop is on the queen's diagonal, and the rook is not standing between them.

## Approaches

### 1. The answer is 1 or 2 (the rook can always do it in 2); it is 1 if the rook shares a row or column with the queen and the bishop is not in between, or the bishop shares a diagonal and the rook is not in between

**Complexity.** O(1).

<!-- code: check_lines -->

## The general form

*Chess questions: first find the upper bound, then check the few cases that do better.*

- 3001 Minimum Moves to Capture The Queen.
- 1222 Queens That Can Attack the King.

## Edge cases

- A piece blocking the line.

## Related problems

- 1222.
