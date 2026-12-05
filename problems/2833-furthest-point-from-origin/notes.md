## The task

Each move is `L`, `R` or `_` (your choice of left or right). Return the furthest you can end up from the start.

## Background

**Free moves all go the same way**, in the direction that is already winning. So the answer is `|L − R|` plus the number of
`_`.

## Approaches

### 1. Send every '_' the same way as the side that already has more moves: the distance is |L - R| + (number of '_')

**Complexity.** O(n).

<!-- code: count_moves -->

## The general form

*Free choices that should all push the same way: count, then add.*

- 2833 Furthest Point From Origin.
- 657 Robot Return to Origin.

## Edge cases

- Only `_` moves.

## Related problems

- 657.
