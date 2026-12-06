## The task

Alice and Bob take 1 or 2 elements from the left. If the taken sum is a multiple of 3, the turn passes; otherwise the same player goes again. Both play
to maximise their own score. Return Alice's score minus Bob's.

## Background

**Work from the end.** `diff[i]` = (score of the player about to move) − (the other's score), using only the elements from `i` on. Both players
maximise their own score, which is the same as maximising this difference.

**One move.** Take 1 or 2 elements with sum `s`:

- `s` is a multiple of 3: the other player moves next, so the rest counts against us: `s − diff[next]`.
- otherwise we move again, so the rest counts for us: `s + diff[next]`.

Take the better option. Sums reach about 10¹⁴, so use 64-bit integers.

## Approaches

### 1. diff[i] = (mover's score - other's score) for the rest of the array from i; taking 1 or 2 elements adds their sum, then the rest counts for the mover again if the sum is not a multiple of 3, or against them if it is

**Complexity.** O(n).

<!-- code: score_difference_dp -->

## The general form

*Two-player games taking from one end: DP from the back on (mover's score − other's score).*

- 4113 Game of Divisible Sums.
- 877 Stone Game.

## Edge cases

- One element (Alice takes it).

## Related problems

- 877, 1406.
