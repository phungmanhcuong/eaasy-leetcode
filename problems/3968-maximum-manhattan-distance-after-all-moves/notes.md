## The task

Follow the moves from the origin; each `_` can be any direction. Return the largest possible Manhattan distance (`|x| + |y|`) at the end.

## Background

**Order does not matter.** Only the final position counts. The fixed moves give `(x, y)`. Each `_` can move along an axis away from the origin (for
example, further in the direction `x` already points), which adds exactly 1. No move adds more than 1, so the answer is `|x| + |y| + (number of _)`.

## Approaches

### 1. Apply the fixed moves to get (x, y); every '_' can step away from the origin along an axis, adding exactly 1, so the answer is |x| + |y| + (number of '_')

**Complexity.** O(n).

<!-- code: free_moves_add_one -->

## The general form

*Wildcard moves with a distance goal: add each wildcard where it helps most.*

- 3968 Maximum Manhattan Distance After All Moves.
- 2833 Furthest Point From Origin.

## Edge cases

- Only `_` moves.

## Related problems

- 2833.
