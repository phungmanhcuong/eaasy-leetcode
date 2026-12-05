## The task

Stones lie on integer grid points (at most one per point). A stone may be removed if **another stone shares
its row or its column**. Return the largest number of stones that can be removed.

## Background

**Graph model.** Connect two stones when they share a row or a column. Within one connected component of `k`
stones, `k − 1` can be removed and one must remain:

- **at least one remains**: the last stone of a component has no partner;
- **`k − 1` are removable**: take a spanning tree of the component and remove stones leaf by leaf (in reverse
  DFS order); each removed stone still has its tree parent, which shares a row or column with it.

```text
answer = number of stones − number of connected components
```

**Building the components without O(n²) edges.** Comparing all pairs of stones is O(n²) (fine for 1,000
stones, wasteful in general). Better: make **rows and columns the nodes** and each stone an **edge** joining
its row to its column. Stones in the same row are then connected through that row node. Union-find over at
most 2n row/column nodes; shift the column ids (`c + 10001`) so that row 3 and column 3 are different nodes.

Count the distinct roots among the stones' rows.

**DFS alternative.** Index stones by row and by column; from a stone, visit all stones of its row and of its
column. Expanding each row and each column list only once keeps the search linear.

**The "rows and columns as nodes" trick** (a bipartite graph whose edges are the cells) recurs in 1632 (rank
transform of a matrix), 2596-style grid constraints, 1267 (count servers that communicate) and matching
problems on grids.

## Approaches

### 1. Union each stone's row with its column; the answer is stones minus connected components

**Complexity.** O(n α(n)) time, O(n) space.

**Choose it when** asked this question.

<!-- code: union_rows_and_columns -->

### 2. DFS over stones through shared rows and columns to count components

**Complexity.** O(n) time and space.

<!-- code: dfs_over_stones -->

## The general form

*"Remove all but one per component": answer = items − components.*

- 947 Most Stones Removed with Same Row or Column.
- 1319 Number of Operations to Make Network Connected (components − 1 cables).
- 684 Redundant Connection (edges − (nodes − components)).
- 1267 Count Servers that Communicate (rows / columns with at least two).
- 765 Couples Holding Hands (swaps = couples − components).

## Edge cases

- A single stone (0).
- No two stones aligned (0).
- A chain alternating rows and columns (one component).
- A row index equal to a column index (must be different nodes).

## Related problems

- 1319, 765 Couples Holding Hands, 547 Number of Provinces, 1632.
