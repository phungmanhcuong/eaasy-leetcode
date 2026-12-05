## The task

Player `i` wins if they picked more than `i` balls of the same colour. Count the winners.

## Background

**Count balls per (player, colour)** and check each player.

## Approaches

### 1. Count balls per (player, colour); player i wins if any colour count is more than i

**Complexity.** O(n + p).

<!-- code: colour_counts -->

## The general form

*Group by two keys, then check a rule per group.*

- 3238 Find the Number of Winning Players.
- 2347 Best Poker Hand.

## Edge cases

- Player 0 needs just one ball.

## Related problems

- 2347.
