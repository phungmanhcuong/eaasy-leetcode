## The task

Two players; the first starts active. Before each game, the roles swap if the score is odd, and swap again on every 6th game (indices 5, 11, …).
The active player gets the game's points. Return (first player's total) − (second player's total).

## Background

**Just follow the rules** with one flag for who is active.

## Approaches

### 1. Track who is active; before each game, swap on an odd score and swap again on every 6th game; add the score to the active player

**Complexity.** O(n).

<!-- code: simulate_turns -->

## The general form

*Rule-by-rule simulation with a small state.*

- 3847 Find the Score Difference in a Game.
- 1688 Count of Matches in Tournament.

## Edge cases

- Both swaps in the same game (they cancel).

## Related problems

- 1688.
