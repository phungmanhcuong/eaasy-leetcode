## The task

From `x`, one operation does one of: divide by 11 (if it divides), divide by 5 (if it divides), subtract 1, or add 1. Return the fewest
operations to reach `y`.

## Background

**If `y ≥ x`,** dividing only makes things smaller, so just add 1 each time: `y − x`.

**Otherwise, BFS.** Every number is a node, and each operation is an edge of length 1. BFS from `x` finds the fewest steps to `y`. There
is no point going above `x + 11` (from there, a few steps down reach a multiple of 11 or 5 at least as well), so the search stays small.

## Approaches

### 1. Each number is a node; the moves are divide by 11, divide by 5, minus 1, plus 1; a BFS from x finds the fewest moves to y (if y >= x, just add 1 each time)

**Complexity.** O(x).

<!-- code: bfs_steps -->

## The general form

*Fewest operations from one number to another: BFS over the numbers.*

- 2998 Minimum Number of Operations to Make X and Y Equal.
- 991 Broken Calculator.

## Edge cases

- `x < y` (only additions).

## Related problems

- 991.
