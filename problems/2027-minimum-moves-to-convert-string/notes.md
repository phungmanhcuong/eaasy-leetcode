## The task

One move turns three consecutive characters into `'O'`. Return the fewest moves to remove every `'X'`.

## Background

**Start each move at the first `X` you meet.** It has to be covered by some move; starting the move exactly there
reaches as far right as possible, which can only help.

## Approaches

### 1. Scan; at the first 'X', use one move covering it and the next two characters, then skip them

**Complexity.** O(n).

<!-- code: cover_three -->

## The general form

*Cover points with fixed-length pieces: start each piece at the first uncovered point.*

- 2027 Minimum Moves to Convert String.
- 1326 Minimum Number of Taps to Open to Water a Garden.

## Edge cases

- No `X` (0).

## Related problems

- 1326.
