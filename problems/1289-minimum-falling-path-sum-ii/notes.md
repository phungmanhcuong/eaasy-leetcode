## The task

Pick one number from each row of an `n × n` grid so that **no two neighbouring rows use the same column**.
Return the smallest possible sum.

## Background

**The basic DP.** Let `sum[r][c]` be the best total for rows `0 … r` ending in column `c`:

```text
sum[r][c] = grid[r][c] + min over columns c' ≠ c of sum[r−1][c']
```

Doing that minimum directly costs O(n) per cell: O(n³) in total.

**Trick: remember only the two smallest values of the row above.** For every column `c`, the minimum over
"all other columns" is the overall smallest value, **unless** that smallest value is in column `c` itself;
then it is the second smallest. So each row needs just three numbers from the previous row: the smallest,
the second smallest, and the column of the smallest. O(n²) total, O(1) extra memory.

**Equal smallest values.** If two columns tie for the smallest, the "second smallest" equals the smallest,
and the rule still works.

**Related:** 931 (falling path: neighbouring columns only), 265 (paint house II: the same two-smallest
trick), 1937.

## Approaches

### 1. For each row, remember the smallest and second smallest path sums and which column gave the smallest

**Complexity.** O(n²) time, O(1) extra space.

<!-- code: two_smallest -->

## The general form

*"Any choice except the same one as last time": keep the best and second best.*

- 1289 Minimum Falling Path Sum II.
- 265 Paint House II.
- 931 Minimum Falling Path Sum.

## Edge cases

- A 1 × 1 grid.
- The same column is cheapest in every row.
- Two columns tie for the smallest.

## Related problems

- 265, 931.
