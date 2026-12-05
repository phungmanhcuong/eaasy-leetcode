## The task

`n` players stand in a row. Each round, the `i`-th player from the front plays the `i`-th from the back (the middle
one goes through when `n` is odd); winners keep their order. Two star players always beat everyone else. Return
the earliest and the latest round in which the two stars can meet.

## Background

**Only the stars' positions matter.** A round is described by the number of players left and the two stars'
positions. With at most 28 players, there are few such states.

**Try every outcome of a round.** Matches that involve a star have a fixed winner. Every other match can go either
way: with 28 players, at most 13 such matches, so at most 2¹³ outcomes for the first round, and far fewer later.
For each outcome, work out where the stars stand in the next round, and recurse. Memoise the results.

**When do they meet?** When their positions add up to `n + 1` (they face each other).

## Approaches

### 1. Memoise on (players left, position of each of the two stars); for a round, try every way the other matches can end, find the stars' new positions, and keep the earliest and latest meeting round

**Complexity.** Small: at most 2¹³ outcomes in the first round, much fewer afterwards.

<!-- code: try_all_outcomes -->

## The general form

*Tournaments with free outcomes: memoise on the few things that matter, try every outcome of a round.*

- 1900 The Earliest and Latest Rounds Where Players Compete.
- 1688 Count of Matches in Tournament.

## Edge cases

- The stars facing each other in round 1.
- Two players.

## Related problems

- 1688.
