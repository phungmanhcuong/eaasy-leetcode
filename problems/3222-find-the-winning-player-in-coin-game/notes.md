## The task

There are `x` coins worth 75 and `y` coins worth 10. Players take turns picking coins worth exactly 115 in total; the player who cannot do
that loses. Alice goes first. Who wins?

## Background

**Only one way to make 115:** one 75-coin and four 10-coins. So the game simply lasts `min(x, y / 4)` turns, and Alice wins when that
number is odd.

## Approaches

### 1. Every turn must take one 75-coin and four 10-coins (that is the only way to make 115); count how many turns are possible; Alice wins if that number is odd

**Complexity.** O(1).

<!-- code: count_turns -->

## The general form

*Games with forced moves: count the moves; the parity decides the winner.*

- 3222 Find the Winning Player in Coin Game.
- 292 Nim Game.

## Edge cases

- No turn possible (Bob wins).

## Related problems

- 292.
