## The task

In a knockout tournament, teams are paired up each round (with an odd number of teams, one team skips a
round). How many matches are played until one team is left?

## Background

**Count the losers, not the rounds.** Every match knocks out exactly one team. In the end, every team except
the winner has been knocked out. So there are exactly `n − 1` matches, no matter how the rounds go.

## Approaches

### 1. Every match knocks out exactly one team and all but the winner are knocked out, so there are n - 1 matches

**Complexity.** O(1).

<!-- code: one_loser_per_match -->

## The general form

*Count events by what each one removes, instead of simulating.*

- 1688 Count of Matches in Tournament.
- 1551 Minimum Operations to Make Array Equal.

## Edge cases

- One team (0).

## Related problems

- 1551.
