## The task

A knight starts on cell `(row, column)` of an `n × n` board and makes exactly `k` moves, each chosen uniformly
among the 8 knight moves. If a move leaves the board, the knight stays off for good. Return the probability
that it is still on the board after `k` moves.

## Background

**Counting paths is impossible (8ᵏ), layering is easy.** The knight's future depends only on where it is and
how many moves remain: a Markov chain. Two equivalent DPs follow.

**Forward: distribute probability mass.** `prob[r][c]` = probability of being on `(r, c)` after `t` moves.
One move sends an eighth of each cell's mass to each of its 8 targets; mass sent off the board disappears.
After `k` rounds, the answer is the mass still on the board.

```text
next[nr][nc] += prob[r][c] / 8          for every knight move that stays on the board
```

**Backward: probability of survival.** `survive(left, r, c)` = probability of staying on the board for `left`
more moves starting from `(r, c)`: 0 if the cell is outside, 1 if `left = 0`, otherwise the **average** of the
8 neighbours' values with `left − 1`. The answer is `survive(k, row, column)`.

Both cost O(k·n²·8): 500 000 cell updates at the limits. The forward version needs only two layers of memory.

**Probability versus counting.** The same DP with `+= count` instead of `+= prob / 8` counts the surviving
move sequences; dividing by 8ᵏ at the end gives the probability, but 8¹⁰⁰ overflows every fixed-width type, so
divide **at each step**. Doubles handle the tiny values without trouble.

**The pattern** (probability or count of being somewhere after k steps of a random walk) recurs in 576 (paths
out of the boundary), 935 (knight dialer), 1230, 808 and 837; for very large `k` the transition can be raised
to a power by repeated squaring of the matrix.

## Approaches

### 1. Push the probability mass forward one move at a time; sum what is left on the board

**Complexity.** O(k·n²) time, O(n²) space.

**Choose it when** asked this question.

<!-- code: dp_forward -->

### 2. Top-down: probability of staying on the board from (r, c) with a number of moves left

**Complexity.** O(k·n²) time and space.

**Choose it when** the recursive definition is easier to state.

<!-- code: memo_survival -->

## The general form

*A random walk for exactly k steps: DP over (steps, position).*

| Problem | Value per state |
|---|---|
| 688 Knight Probability in Chessboard | probability of still being inside |
| 576 Out of Boundary Paths | number of paths that leave (modulo) |
| 935 Knight Dialer | number of sequences on a keypad |
| 1230 Toss Strange Coins | probability of exactly j heads |
| 837 New 21 Game | probability with a sliding-window sum |

## Edge cases

- `k = 0` (probability 1).
- A board so small that every move leaves (`n ≤ 2`, or the centre of 3 × 3).
- Very small probabilities (long walks).
- Starting in a corner.

## Related problems

- 576 Out of Boundary Paths, 935 Knight Dialer, 1230 Toss Strange Coins, 808 Soup Servings.
