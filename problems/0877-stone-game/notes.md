## The task

An **even** number of piles lies in a row and the **total is odd**. Alice and Bob alternately take a whole pile
from either end, Alice first; the player with more stones wins. With optimal play, does Alice win?

## Background

**The general tool: minimax DP on the score difference.** For a game where players alternately take from the
ends of an interval, define

```text
diff(i, j) = the best (own score − opponent's score) the player to move can secure on piles[i … j]
diff(i, i) = piles[i]
diff(i, j) = max( piles[i] − diff(i+1, j),   piles[j] − diff(i, j−1) )
```

After a move the opponent is the one to move on the smaller interval, and whatever advantage they can secure
there is **subtracted** from ours: the minus sign is the whole of minimax. Alice wins iff `diff(0, n−1) > 0`.
O(n²) states; one array suffices if intervals are processed by increasing length.

Tracking the **difference** instead of both scores halves the state: the standard device for two-player
zero-sum games (486 Predict the Winner is this DP without the special conditions; 1140, 1406, 1690 are
variants).

**The special conditions make the answer constant.** Colour the piles alternately: indices 0, 2, 4, … "even"
and 1, 3, 5, … "odd". With an even number of piles, the two ends always have **different colours**, and after
Alice takes an end of one colour, both ends available to Bob have the **other** colour. So Alice can decide to
collect **all** piles of one colour: always take the end of her colour. Since the total is odd, one colour
class has the larger sum; Alice picks it and wins. Hence `return true`.

This strategy shows that Alice *can* win, not how to win by the most; the DP gives the optimal margin.

**Greedy does not work.** Always taking the larger end can lose: with `[3, 2, 10, 4]` the greedy first move is
4, after which Bob takes 10 and wins 12 to 7; taking 3 first leaves `[2, 10, 4]`, and whichever end Bob takes,
Alice gets the 10.

## Approaches

### 1. Interval DP on the best score difference the player to move can secure

**Complexity.** O(n²) time, O(n) space.

**Choose it when** the rules are general (odd number of piles, ties possible): problem 486.

<!-- code: interval_dp_difference -->

### 2. With an even number of piles and an odd total, the first player always wins

**Complexity.** O(1).

**Choose it when** the parity argument can be given.

<!-- code: first_player_always_wins -->

## The general form

*Two-player take-away games: DP on the score difference; look for a parity or symmetry strategy first.*

| Problem | State | Note |
|---|---|---|
| 486 Predict the Winner | interval | the plain version of this DP |
| 877 Stone Game | interval | always true by the colouring argument |
| 1140 Stone Game II | (index, M) | suffix sums |
| 1406 Stone Game III | index | take 1-3 from the front |
| 1690 Stone Game VII | interval | score = sum of what remains |
| 292 Nim Game, 810, 1025 | none | decided by an invariant |

## Edge cases

- Two piles (take the larger).
- A very large pile that is not at an end.
- Inputs where the greedy "larger end" choice is not the winning move.

## Related problems

- 486 Predict the Winner, 1140 Stone Game II, 1406 Stone Game III, 292 Nim Game.
