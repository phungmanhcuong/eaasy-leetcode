## The task

Two players alternately pick a number from `1 … maxChoosableInteger`; **each number can be used only once**. The
picks are added to a running total, and the player whose pick makes the total reach or exceed `desiredTotal`
wins. Decide whether the first player can force a win with perfect play.

## Background

**Win/lose positions (problem 292).** A position is winning for the player to move if **some** move wins at once
or leads to a position that is **losing** for the opponent; it is losing if every move leads to a winning
position for the opponent. A recursive search implements this definition directly.

**What is the state?** Because numbers cannot be reused, the position is determined by the **set of numbers
already taken**. With at most 20 numbers a set fits in the bits of an integer: bit `x − 1` set means `x` is
used. The running total does not need to be part of the key: it is the sum of the used numbers, a function of
the mask.

**Memoisation.** The same set can be reached by many different orders of picks (`{3, 5}` via 3-then-5 or
5-then-3… with the same player to move, since the number of picks is the same). There are `2ⁿ` sets against
`n!` move sequences: 1 048 576 against 2.4·10¹⁸ for n = 20. Each state is solved once: O(2ⁿ · n).

**Two shortcuts before the search.**

- `desiredTotal ≤ 0`: the first player has already won.
- `1 + 2 + … + n < desiredTotal`: the total can never be reached; by the problem's rules nobody wins, so the
  answer is false. Without this check the search would report nonsense for unreachable totals.

**The pattern.** *Game or arrangement problems where each item is used at most once and n ≤ about 20:* a bitmask
of used items is the DP state. It is the same state as in 526 (Beautiful Arrangement), 698 (partition into
equal subsets), 847 (shortest path visiting all nodes) and the travelling salesman DP.

## Approaches

### 1. Minimax over the set of used numbers (bitmask) with a memo

**Complexity.** O(2ⁿ · n) time, O(2ⁿ) memory.

<!-- code: memo_bitmask -->

## The general form

See the game table in [problem 292](../0292-nim-game/README.md). Bitmask DP over "which items are used":

| Problem | What a state means | Value stored |
|---|---|---|
| 464 Can I Win | numbers already picked | does the player to move win |
| 526 Beautiful Arrangement | numbers already placed | number of ways |
| 698 Partition to K Equal Sum Subsets | elements already assigned | reachable or not |
| 847 Shortest Path Visiting All Nodes | nodes visited (+ current node) | shortest length |
| 1986 Minimum Number of Work Sessions | tasks done | fewest sessions |

## Edge cases

- `desiredTotal ≤ 0` (true).
- A total larger than the sum of all numbers (false: unreachable).
- A total reachable by the first pick.
- A total exactly equal to the sum of all numbers (the parity of `n` decides who takes the last number).

## Related problems

- 292 Nim Game, 486 Predict the Winner, 526 Beautiful Arrangement, 698 Partition to K Equal Sum Subsets.
