## The task

In a bowling game each turn knocks down some pins. A turn counts double if the player hit 10 in either of the two turns
before it. Return 1 if player 1 scores more, 2 if player 2 does, 0 for a draw.

## Background

**Follow the scoring rule** for each player and compare.

## Approaches

### 1. Add up each player's pins, doubling a turn if either of the two turns before it was a strike (10 pins); compare the totals

**Complexity.** O(n).

<!-- code: score_both -->

## The general form

*Scoring rules that look back a few steps: check the last few items.*

- 2660 Determine the Winner of a Bowling Game.
- 682 Baseball Game.

## Edge cases

- Strikes in the first turns.

## Related problems

- 682.
