## The task

Walk from the top-left to the bottom-right cell, moving only right or down. Each cell holds 0, 1 or 2 and adds that much to the score. Cells holding
1 or 2 cost 1; cells holding 0 are free. With a budget of `k`, return the highest score, or −1 if every path costs more than `k`.

## Background

**Grid DP with the money spent.** `best[i][j][c]` is the highest score reaching `(i, j)` having spent exactly `c`. Arrive from above or the left and
pay this cell's cost.

**Cap the budget.** A path has at most `m + n − 1` cells, so it never spends more than that. Budgets beyond it do not matter.

## Approaches

### 1. best[i][j][c] = highest score reaching (i, j) having spent exactly c (cells with 1 or 2 cost 1, cells with 0 are free); a path has at most m + n - 1 cells, so the budget can be capped there

**Complexity.** O(m · n · min(k, m + n)).

<!-- code: score_by_cost -->

## The general form

*Grid paths with a budget: add the amount spent to the DP state, capped by the longest possible spend.*

- 3742 Maximum Path Score in a Grid.
- 3418 Maximum Amount of Money Robot Can Earn.

## Edge cases

- Every path is over budget (−1).

## Related problems

- 3418.
