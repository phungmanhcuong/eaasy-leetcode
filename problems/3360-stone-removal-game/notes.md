## The task

Alice removes exactly 10 stones, then Bob removes exactly 9, then Alice 8, and so on. A player who cannot remove the required number loses.
Does Alice win?

## Background

**Just play it out.** The number to remove goes down by 1 every turn, so the game lasts at most 10 turns.

## Approaches

### 1. Play the game: remove 10, 9, 8, ... stones in turn; whoever cannot take the required number loses

**Complexity.** O(1).

<!-- code: play_out -->

## The general form

*Games with no choices: simulate.*

- 3360 Stone Removal Game.
- 292 Nim Game.

## Edge cases

- Fewer than 10 stones (Alice loses at once).

## Related problems

- 292.
