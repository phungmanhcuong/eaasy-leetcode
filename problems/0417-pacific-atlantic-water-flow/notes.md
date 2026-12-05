## The task

A grid of heights is an island. The Pacific touches its top and left edges, the Atlantic its bottom and right
edges. Rain water flows from a cell to a neighbouring cell of **equal or lower** height, and off the island
into an ocean from an edge cell. Return all cells from which water can reach **both** oceans.

## Background

**The direct approach repeats work.** "From each cell, search where the water can go" is one search per cell:
O((mn)²).

**Reverse the question.** Instead of asking, for each cell, *which ocean can it reach*, ask for each ocean,
*which cells can reach it*. Start from the ocean's border cells and walk **against the flow**: from a cell to a
neighbour of **equal or greater** height (water could have come down from there). Everything reached this way
can drain into that ocean. Two such searches, one per ocean, visit each cell at most once each; the answer is
the **intersection** of the two reached sets.

Reversing the edges and starting from the targets, all at once, is a standard move whenever many sources share
few targets: 542 (01 Matrix), 994 (Rotting Oranges), 1162, 130 (Surrounded Regions: start from the border).

**Multi-source search.** All border cells of an ocean are sources of the same search: initialise the queue (or
call the DFS) with all of them and share one visited set. The cost is that of a single traversal.

**The comparison.** Forward, water moves to `≤`; backward, the search moves to `≥`. Equal heights are passable
in both directions, which is why a visited set is needed (plateaus would otherwise loop).

**The corners** top-right and bottom-left touch both oceans and are always in the answer.

**Recursion depth.** DFS can go as deep as the number of cells (200 × 200 here); BFS avoids the question.

## Approaches

### 1. Search uphill from each ocean's border; answer = cells reached from both

**Complexity.** Two traversals: O(m·n) time and space.

**Choose it when** asked this question.

<!-- code: dfs_from_oceans -->

### 2. The same with breadth-first search

**Complexity.** O(m·n) time and space, no recursion.

**Choose it when** the grid is large enough for recursion depth to matter.

<!-- code: bfs_from_oceans -->

## The general form

*Start the search from the targets (often the border) instead of from every cell:*

| Problem | Sources | Rule |
|---|---|---|
| 417 Pacific Atlantic Water Flow | each ocean's border | move to equal or higher cells; intersect |
| 130 Surrounded Regions, 1020 Number of Enclaves | border cells of one kind | mark what is connected to the border |
| 542 01 Matrix, 1162 As Far from Land as Possible | all zeros / all land | BFS distance |
| 994 Rotting Oranges | all rotten oranges | BFS by minutes |
| 407 Trapping Rain Water II | the border, lowest first | priority queue |

## Edge cases

- A single cell (it touches both oceans).
- A single row or column.
- Plateaus (equal heights flow both ways).
- A pit that cannot drain anywhere is still counted only if a path of non-increasing heights exists.

## Related problems

- 130 Surrounded Regions, 542 01 Matrix, 200 Number of Islands, 407 Trapping Rain Water II.
