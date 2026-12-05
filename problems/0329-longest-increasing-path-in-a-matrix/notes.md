## The task

In a matrix of integers, a path moves between cells that share a side and must be **strictly increasing**.
Return the length (number of cells) of the longest such path.

## Background

**The grid is a directed acyclic graph.** Draw an edge from each cell to every neighbour with a strictly larger
value. Because values strictly increase along edges, no path can return to a cell: there are **no cycles**. The
task is the **longest path in a DAG**, which, unlike the longest path in a general graph, is easy.

**Why no "visited" set is needed.** In an ordinary grid search a visited marker prevents walking in circles.
Here the strict inequality already prevents it, which has an important consequence: the longest path starting
at a cell does **not depend on how the cell was reached**. It is a function of the cell alone, so it can be
**memoised**:

```text
longest(cell) = 1 + max( longest(nb)  for each neighbour nb with a larger value ),   or 1 if there is none
```

Each cell is computed once and looks at four neighbours: O(m·n) in total, although the number of paths is
exponential. (Compare problem 79, Word Search, where the path may not reuse cells and the state includes the
whole path: no memoisation possible.)

**The same computation without recursion: topological order.** Process the DAG in layers, as in Kahn's algorithm
(problem 207). Layer 1 holds the cells with no smaller neighbour (local minima). Removing a layer releases the
cells all of whose smaller neighbours are gone; they form the next layer. A cell lands in layer `k` exactly when
the longest path ending at it has `k` cells, so the number of layers is the answer. No recursion depth to
worry about.

**Alternative order.** Sorting all cells by value and filling the DP in that order also works (a cell depends
only on cells with other values), at O(mn log(mn)).

## Approaches

### 1. Depth-first search with a memo: longest path starting at each cell

**Complexity.** O(m·n) time and space. The recursion can be as deep as the longest path (up to m·n cells).

**Choose it when** asked this question.

<!-- code: dfs_memo -->

### 2. Peel the cells in layers (Kahn): the number of layers is the answer

**Complexity.** O(m·n) time and space, iterative.

**Choose it when** recursion depth is a concern, or to show the DAG view explicitly.

<!-- code: topological_layers -->

## The general form

*Longest (or counted) paths where every step strictly increases some quantity:* the state graph is a DAG, so
memoise per node.

- 329 Longest Increasing Path in a Matrix.
- 2328 Number of Increasing Paths in a Grid (count instead of maximise: the same memo with sums).
- 300 Longest Increasing Subsequence (the DAG over indices).
- 1048 Longest String Chain, 1857 Largest Color Value in a Directed Graph (DP in topological order).
- 310 Minimum Height Trees (peeling in layers on a tree).

## Edge cases

- A single cell.
- All values equal (every path has length 1).
- A path that winds through every cell (deep recursion).
- Equal neighbours (a plateau cannot be crossed).

## Related problems

- 2328 Number of Increasing Paths in a Grid, 300 Longest Increasing Subsequence, 207 Course Schedule, 200 Number
  of Islands.
