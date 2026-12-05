## The task

A ball starts at a cell of an `m × n` grid and can be moved to one of the four adjacent cells, at most
`maxMove` times; it may be moved across the border, out of the grid. Count the number of move sequences that
take the ball out of the grid, modulo 10⁹ + 7.

## Background

**Paths may revisit cells**, so there is no "visited" structure and the number of paths grows like 4ᵏ:
counting them one by one is impossible, and the cell alone is not a state (the remaining number of moves
matters).

**State: (cell, number of moves).** Two equivalent formulations:

**Forward, layer by layer.** `ways[r][c]` = number of move sequences of the current length that end at `(r, c)`
without having left the grid. One more move spreads each count to the four neighbours; whatever falls
**outside** is added to the answer and not carried on (the path is finished). Repeat `maxMove` times. Only the
previous layer is needed.

**Backward, by recursion.** `count(r, c, left)` = number of ways to leave from `(r, c)` using at most `left`
moves: 1 if the position is already outside; 0 if no moves are left; otherwise the sum over the four
neighbours with `left − 1`. Memoise on the three parameters.

Both have `m · n · maxMove` states and 4 transitions each: 50 · 50 · 50 · 4 = 500 000 steps.

**"At most" for free.** A path is counted at the moment it leaves, whatever its length, so all lengths from 1
to `maxMove` are included automatically.

**Modulus.** Reduce regularly; in Java, add into a `long` before reducing so that four terms below 10⁹ + 7 do
not overflow.

**The pattern: counting walks of bounded length.** The state must include the step count because the graph has
cycles; a layer-by-layer sweep (or, for huge step counts, a matrix power) is the standard tool. Same shape:
688 Knight Probability in Chessboard (probabilities instead of counts), 935 Knight Dialer, 1269 Number of Ways
to Stay in the Same Place.

## Approaches

### 1. DP layer by layer: number of ways to be at each cell after k moves; count what leaves the grid

**Complexity.** O(maxMove · m · n) time, O(m · n) space.

**Choose it when** asked this question.

<!-- code: dp_by_moves -->

### 2. Recursion on (row, column, moves left) with a memo

**Complexity.** O(maxMove · m · n) time and space.

**Choose it when** deriving the recurrence.

<!-- code: memo_dfs -->

## The general form

*Count (or weigh) walks of a given length on a graph with cycles: DP over (node, steps).*

| Problem | Per step | Accumulates |
|---|---|---|
| 576 Out of Boundary Paths | 4 moves | paths that exit |
| 688 Knight Probability in Chessboard | 8 knight moves | probability of staying |
| 935 Knight Dialer | knight moves on a keypad | number of sequences |
| 1269 Number of Ways to Stay in the Same Place | left, right, stay | ways to be back at 0 |
| 62 / 63 Unique Paths | only right and down: no cycles | no step dimension needed |

## Edge cases

- `maxMove = 0` (no path).
- A 1 × 1 grid (every move exits).
- A start too far from every border to get out in time.
- Counts beyond 32 bits (the modulus).

## Related problems

- 688 Knight Probability in Chessboard, 935 Knight Dialer, 62 Unique Paths, 1269.
