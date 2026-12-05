## The task

Each match is `[winner, loser]`. Return two sorted lists: players who never lost, and players who lost exactly once.
Only players who played at least one match count.

## Background

**Count losses per player.** A winner must be recorded too (with 0 losses), or players who never lost would be missing.

## Approaches

### 1. Count each player's losses (players who only won get 0); list the players with 0 losses and with exactly 1, sorted

**Complexity.** O(m log m).

<!-- code: loss_counts -->

## The general form

*Group players by a count: one count map, then filter and sort.*

- 2225 Find Players With Zero or One Losses.
- 997 Find the Town Judge.

## Edge cases

- Nobody lost exactly once.

## Related problems

- 997.
