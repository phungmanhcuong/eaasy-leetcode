## The task

You start at `S` (bottom-right) and must reach `E` (top-left), moving up, left, or diagonally up-left. Cells
hold digits (collected as score) or `X` (blocked). Return `[best score, number of paths with that best
score]` (count modulo 10⁹ + 7), or `[0, 0]` if `E` cannot be reached.

## Background

**A grid DP that keeps two numbers per cell.** Because moves only go up and left, each cell depends only on
the three cells below / right of it. For each cell store:

- `score`: the best total collected on the way from `S` to this cell;
- `ways`: how many paths achieve exactly that best total.

**Combining the three neighbours.**

- A neighbour with a **higher** score replaces the current best, and its `ways` replaces the count.
- A neighbour with an **equal** score adds its `ways`.
- A lower score is ignored.

Then add the cell's own digit (not for `E` or `S`).

**"Best value plus how many ways reach it"** is a common pair: 673 (number of longest increasing
subsequences), 1976 (number of shortest paths), 62 (unique paths).

## Approaches

### 1. DP from the start corner: for each cell keep the best score and how many paths reach that best score

**Complexity.** O(n²) time and space.

<!-- code: dp_score_and_count -->

## The general form

*Optimise and count at the same time: keep (best value, number of ways to get it).*

- 1301 Number of Paths with Max Score.
- 673 Number of Longest Increasing Subsequence.
- 1976 Number of Ways to Arrive at Destination.
- 64 Minimum Path Sum, 62 Unique Paths.

## Edge cases

- `E` unreachable (`[0, 0]`).
- Several paths with the same best score.
- All cells zero (every path ties).

## Related problems

- 673, 1976, 64.
