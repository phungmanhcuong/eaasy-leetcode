## The task

A row has pieces `L`, `R` and blanks `_`. An `L` can move left into a blank, an `R` right into a blank, any number of
times. Can `start` become `target`?

## Background

**Pieces never jump over each other.** So the k-th piece in `start` must be the k-th piece in `target`: the same letter,
in the same order.

**Direction.** An `L` may only end up at the same place or further left; an `R` at the same place or further right. If
every pair passes these checks, the moves can be done one by one without pieces blocking each other.

## Approaches

### 1. Pieces never pass each other, so the k-th piece of start must become the k-th piece of target: same letter, and an L may only have moved left, an R only right

**Complexity.** O(n).

<!-- code: pair_pieces -->

## The general form

See [problem 777](../0777-swap-adjacent-in-lr-string/README.md): sliding pieces that cannot pass: match them in order
and check each one's direction.

- 2337 Move Pieces to Obtain a String.
- 777 Swap Adjacent in LR String.

## Edge cases

- Different numbers of pieces.

## Related problems

- 777.
