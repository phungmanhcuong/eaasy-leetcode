## The task

Two players alternately take a number from **either end** of an array and add it to their score; player 1
starts. Both play optimally. Return true if player 1 ends with a score at least as large as player 2's.

## Background

**Greedy fails.** Taking the larger end can open the way to an even larger number for the opponent
(`[1, 5, 233, 7]`: taking 7 gives away 233; taking 1 forces the opponent to uncover it).

**Minimax with one number per state: the score difference.** Tracking both players' scores is unnecessary. Let

```text
diff(i, j) = the largest (score of the player to move − score of the other player)
             obtainable on the remaining numbers nums[i … j]
```

If the player takes `nums[i]`, the opponent becomes "the player to move" on `nums[i+1 … j]` and will secure
`diff(i+1, j)` **against** us. So:

```text
diff(i, i) = nums[i]
diff(i, j) = max( nums[i] − diff(i+1, j),   nums[j] − diff(i, j−1) )
```

Player 1 wins or ties when `diff(0, n−1) ≥ 0`.

**The subtraction encodes the alternation of turns.** "My gain minus the best my opponent can then achieve
against me" is the *negamax* form of minimax: one function serves both players, because the game looks the same
from whoever is to move. It is the standard formulation for zero-sum games (877, 1140, 1406, 1690).

**The states are intervals** (the remaining numbers are always contiguous): O(n²) of them, O(1) work each. The
table can be rolled into one row: for a fixed `i`, `diff[j]` depends on the previous row's `diff[j]` and the
current row's `diff[j−1]`.

**A shortcut for an even count** (problem 877 exploits it): player 1 can choose to take all even-indexed or all
odd-indexed numbers, whichever set is larger, so with an even number of elements player 1 never loses.

## Approaches

### 1. Interval DP on the best score difference the player to move can secure

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: interval_dp_difference -->

### 2. The same recurrence, top-down with memo

**Complexity.** O(n²) time and space.

**Choose it when** deriving the recurrence.

<!-- code: memo_recursion -->

## The general form

See the game table in [problem 292](../0292-nim-game/README.md). *Two players, alternating, zero-sum: DP on the
score difference from the mover's point of view.*

| Problem | State | Moves |
|---|---|---|
| 486 Predict the Winner, 877 Stone Game | interval [i, j] | take either end |
| 1140 Stone Game II | (start index, M) | take 1 … 2M piles from the front |
| 1406 Stone Game III | start index | take 1, 2 or 3 from the front |
| 1690 Stone Game VII | interval | remove an end, score the remaining sum |
| 464 Can I Win | set of used numbers | win/lose instead of a score |

## Edge cases

- A single number (player 1 takes it).
- Equal totals (a tie counts as a win for player 1).
- An even number of elements (player 1 cannot lose).
- A large value that neither player wants to expose.

## Related problems

- 877 Stone Game, 1140 Stone Game II, 1406 Stone Game III, 375 Guess Number Higher or Lower II.
