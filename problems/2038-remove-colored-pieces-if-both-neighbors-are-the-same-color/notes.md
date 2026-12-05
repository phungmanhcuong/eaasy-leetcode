## The task

Alice may remove an `A` whose two neighbours are both `A`; Bob likewise with `B`. They alternate, Alice first; whoever
cannot move loses. Does Alice win?

## Background

**The players never affect each other.** Removing a middle `A` from a run of `A`s only shortens that run; it never
creates or destroys a `BBB`. So each player simply has a fixed number of moves: the number of positions in the middle
of a run of three or more of their letter.

**Alice moves first**, so she wins exactly when she has more moves than Bob.

## Approaches

### 1. A move never changes what the other player can do, so count each player's possible moves: every 'AAA' window for Alice and 'BBB' for Bob; Alice wins if she has more

**Complexity.** O(n).

<!-- code: count_triples -->

## The general form

*Games where the players' moves do not interact: count each player's moves.*

- 2038 Remove Colored Pieces if Both Neighbors are the Same Color.
- 1927 Sum Game.

## Edge cases

- Equal counts (Bob wins).

## Related problems

- 1927.
