## The task

Even rows are shifted left by `k`, odd rows right by `k` (cyclically). Is the matrix the same as before?

## Background

**Left or right does not matter here.** A row looks the same after a left shift by `k` exactly when it looks the same after a right
shift by `k`: both mean `row[j] = row[(j + k) % n]` for every `j`. So check that for every row.

## Approaches

### 1. Shifting a row left or right by k gives the same row exactly when the row equals itself rotated by k; check every row

**Complexity.** O(m · n).

<!-- code: rotate_check -->

## The general form

*"Unchanged by a rotation": compare each item with the item `k` places on.*

- 2946 Matrix Similarity After Cyclic Shifts.
- 796 Rotate String.

## Edge cases

- `k` a multiple of the row length (always true).

## Related problems

- 796.
