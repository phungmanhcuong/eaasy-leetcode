## The task

Return the fewest bishop moves from `source` to `target` on an empty 8 × 8 board, or −1.

## Background

**Colours.** A bishop moves diagonally, so `row + column` keeps its parity: it never leaves its colour. Different colours: −1.

**One or two moves.** If the squares share a diagonal (`|Δrow| = |Δcol|`), one move. Otherwise, on the same colour, some square lies on a diagonal of
both, and on an 8 × 8 board such a square is always inside the board, so two moves are enough.

## Approaches

### 1. A bishop never changes square colour, so different colours mean -1; on the same diagonal it takes 1 move; otherwise 2 moves always suffice (through a square on both diagonals)

**Complexity.** O(1).

<!-- code: colour_and_diagonal -->

## The general form

*Chess piece distances: colour parity first, then a few direct cases.*

- 4034 Minimum Bishop Moves to Reach Target.
- 3001 Minimum Moves to Capture The Queen.

## Edge cases

- Squares on the same diagonal (1).

## Related problems

- 3001, 3996.
