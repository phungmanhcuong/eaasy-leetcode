## The task

Two players take turns removing 1, 2 or 3 stones from a heap; whoever takes the last stone wins. You move first
and both play perfectly. Given the heap size `n`, can you win?

## Background

**Winning and losing positions.** In a game of this kind (two players, full information, no draws, the game
always ends) every position is either *winning* or *losing* for the player to move, by a recursive definition:

```text
a position is WINNING if some move leads to a position that is LOSING for the opponent
a position is LOSING  if every move leads to a position that is WINNING for the opponent
```

With no stones left, the player to move has lost. Work upwards:

```text
stones:   0  1  2  3  4  5  6  7  8  9 …
          L  W  W  W  L  W  W  W  L  W …
```

1, 2, 3 are winning (take everything). 4 is losing: any move leaves 1, 2 or 3 for the opponent. 5, 6, 7 are
winning (move to 4). 8 is losing. The pattern has period 4.

**Why multiples of 4 lose (the pairing strategy).** Whatever the first player takes from a multiple of 4 (say
`k` stones, 1 ≤ k ≤ 3), the second player takes `4 − k`. Each round removes exactly 4 stones, the heap stays a
multiple of 4 on the first player's turn, and the second player takes the last stone. Conversely, from a
non-multiple of 4 the first player moves to a multiple of 4 and becomes the "second player" of that argument.

In general, with moves of 1 … m stones, the losing positions are the multiples of `m + 1`.

**The table is the method; the formula is its result.** For games where no pattern is visible (other move sets,
several heaps, moves that depend on the position), the win/lose table or a memoised search is the tool. Here the
table also shows why a DP solution is useless at the limit: `n` goes up to 2³¹ − 1, and only the closed form
answers in constant time. Compute small cases, look for the pattern, then prove it: that is the standard route
through game problems.

## Approaches

### 1. The first player loses exactly when n is a multiple of 4

**Complexity.** O(1).

**Choose it when** asked this question; give the pairing argument.

<!-- code: mod_four -->

### 2. Win/lose table, three states kept

Each position depends on the previous three.

**Complexity.** O(n) time: correct, and far too slow for `n` near 2³¹ (marked slow). It is here to show where the
pattern comes from.

<!-- code: dp_small -->

## The general form

*Decide the winner of a two-player game with perfect play:*

| Problem | Tool |
|---|---|
| 292 Nim Game | pattern in the win/lose table, proved by pairing |
| 1025 Divisor Game, 877 Stone Game | parity / symmetry arguments |
| 486 Predict the Winner, 1140 Stone Game II, 1406 Stone Game III | minimax DP: best score difference from each state |
| 464 Can I Win, 294 Flip Game II | memoised search over states (bitmask) |
| several independent heaps (classic Nim), 1908 Game of Nim | XOR of heap sizes; Sprague-Grundy numbers in general |
| 375 Guess Number Higher or Lower II | minimax over a range (worst case cost) |

## Edge cases

- 1, 2, 3 (win at once); 4 (the smallest losing heap).
- Very large `n`.

## Related problems

- 1025 Divisor Game, 877 Stone Game, 486 Predict the Winner, 294 Flip Game II.
