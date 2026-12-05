## The task

In an `n × n` grid you may paint each column black from the top down to any height. Afterwards, a white cell scores its value if a cell
right next to it (left or right) is black. Return the highest total score.

## Background

**Each column is just a height.** Column `j` is black for rows `0 … h_j − 1`. Its white cell in row `i` scores when a neighbouring column is
painted lower than it: `i < max(h_{j−1}, h_{j+1})`. So column `j` scores its cells from row `h_j` to `max(h_{j−1}, h_{j+1})`, which a prefix
sum gives in O(1).

**DP column by column.** The state is (height of the previous column `a`, height of the current column `b`). When the next height `c` is
chosen, the current column's score is known: rows `b … max(a, c)`. That is O(n) choices of `a` for each `(b, c)`.

**Making each step O(1).** Split on whether `a ≤ c` or `a > c`:

- `a ≤ c`: the score uses `c`, so we only need the best value over `a ≤ c` (a prefix maximum);
- `a > c`: the score uses `a`, so precompute the best of (value + score with `a`) over `a > c` (a suffix maximum).

## Approaches

### 1. Each column is painted black from the top down to some height; a white cell scores if a neighbouring column is painted lower than it; go column by column with state (previous height, current height); prefix and suffix maximums make each step O(1)

**Complexity.** O(n³).

<!-- code: column_heights -->

## The general form

*Choose a height per column with scores that depend on neighbours: DP on the last two heights, with prefix/suffix maximums to drop a
loop.*

- 3225 Maximum Score From Grid Operations.
- 1594 Maximum Non Negative Product in a Matrix.

## Edge cases

- One column (no neighbours: 0).

## Related problems

- 1594.
