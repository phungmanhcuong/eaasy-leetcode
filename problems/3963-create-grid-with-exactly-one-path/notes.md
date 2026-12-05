## The task

Build any `m × n` grid of free (`.`) and blocked (`#`) cells with exactly one path from the top-left to the bottom-right cell, moving only right or
down.

## Background

**Make the path an "L".** Leave the top row and the right column free and block everything else. From the top row, going down is blocked (except in the
last column), so the path must go right to the end of the row and then down the right side. There is no other choice anywhere.

Any grid with exactly one path is accepted, so the tests count the paths instead of comparing with one fixed answer.

## Approaches

### 1. Leave only the top row and the right column free and block every other cell; the only path goes right along the top, then down the right side

**Complexity.** O(m · n).

<!-- code: top_row_then_right_column -->

## The general form

*"Construct any valid object": pick a simple shape that obviously works.*

- 3963 Create Grid With Exactly One Path.
- 62 Unique Paths.

## Edge cases

- One row or one column (the whole grid is free).

## Related problems

- 62, 63.
