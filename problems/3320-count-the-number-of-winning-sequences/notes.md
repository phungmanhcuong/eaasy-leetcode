## The task

Alice's moves are fixed (`F`, `W` or `E` each round). Bob never plays the same creature twice in a row. In each round, F beats E, W beats F,
and E beats W; the winner of a round gets a point. Count Bob's sequences that end with more points than Alice, modulo 10⁹ + 7.

## Background

**Only two things matter as we go:** Bob's last creature (for the "no repeat" rule) and the score difference so far.

**DP by round.** For each state, count how many sequences reach it. Each round, Bob tries all 3 creatures except his last one; the score
difference moves by +1, 0 or −1. At the end, count the states where Bob is ahead.

## Approaches

### 1. Go round by round, keeping for each (Bob's last creature, Bob's points minus Alice's points) how many sequences get there; Bob may not repeat his last creature; at the end count the states where Bob is ahead

**Complexity.** O(n² · 9).

<!-- code: round_dp -->

## The general form

*Count sequences by final score: DP over (last choice, score difference).*

- 3320 Count The Number of Winning Sequences.
- 1223 Dice Roll Simulation.

## Edge cases

- One round.

## Related problems

- 1223.
