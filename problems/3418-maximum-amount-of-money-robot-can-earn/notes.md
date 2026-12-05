## The task

A robot goes from the top-left to the bottom-right of a grid, moving only right or down. A cell with a value of 0 or more gives that many coins. A
negative cell is a robber who takes that many coins (the total may go negative). The robot can stop up to 2 robbers. Return the most money it can
end with.

## Background

**Grid path DP with an extra counter.** `best[i][j][t]` is the most money on reaching `(i, j)` after stopping `t` robbers. Arrive from above or
from the left. At a robber cell, either lose the coins (same `t`) or stop the robber (from `t − 1`, no loss).

## Approaches

### 1. best[i][j][t] = most money on reaching (i, j) having used t of the 2 neutralisations; at a robber cell you either lose the coins or spend one neutralisation

**Complexity.** O(m · n).

<!-- code: paths_with_shields -->

## The general form

*Grid paths with a few "special moves": add how many are used to the DP state.*

- 3418 Maximum Amount of Money Robot Can Earn.
- 64 Minimum Path Sum.

## Edge cases

- A robber on the start cell.
- Every cell negative.

## Related problems

- 64.
