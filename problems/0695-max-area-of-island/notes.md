## The task

In a grid of 0s (water) and 1s (land), an island is a group of land cells connected horizontally or
vertically. Return the area (number of cells) of the largest island, or 0 if there is none.

## Background

[Problem 200](../0200-number-of-islands/README.md) asked *how many* connected components there are; this one
asks for the **size of the largest**. The traversal is the same; it returns a count.

**Flood fill.** Scan the grid; at every land cell not yet visited, start a DFS or BFS that visits the whole
island and counts its cells. Each cell is visited once: O(m·n).

- **Mark a cell when it is pushed**, not when it is popped: otherwise the same cell can be pushed by several
  neighbours and counted more than once.
- Marking can use a separate `seen` array (input untouched) or overwrite the grid cell with 0 ("sinking" the
  island) when modifying the input is acceptable.
- A recursive DFS is the shortest to write; an explicit stack avoids deep recursion on large islands
  (2500 cells here).

**Union-find with sizes.** Treat every land cell as a node and union it with its land neighbours; keep the
size of each component at its root and merge sizes on union. Scanning row by row, only the neighbours
**above** and **to the left** need to be joined (the other two will join later from their side). The largest
root size is the answer. This version also handles land that **appears over time** (305 Number of Islands II,
827 Making A Large Island).

## Approaches

### 1. Flood-fill each unvisited land cell and count the cells reached

**Complexity.** O(m·n) time and space.

**Choose it when** asked this question.

<!-- code: dfs_flood_fill -->

### 2. Union-find over the land cells, tracking component sizes

**Complexity.** O(m·n·α(m·n)) time, O(m·n) space.

**Choose it when** cells are added incrementally, or component sizes are needed afterwards.

<!-- code: union_find_sizes -->

## The general form

*Connected components of a grid, with an aggregate per component:*

| Problem | Aggregate |
|---|---|
| 200 Number of Islands | count of components |
| 695 Max Area of Island | largest size |
| 463 Island Perimeter | border edges |
| 827 Making A Large Island | sizes by component id, then try each water cell |
| 1254 Number of Closed Islands, 130 Surrounded Regions | components not touching the border |
| 694 Number of Distinct Islands | the shape, normalised |

## Edge cases

- No land (0).
- Cells touching only diagonally (separate islands).
- One island covering the whole grid.
- A single row or column.

## Related problems

- 200 Number of Islands, 827 Making A Large Island, 463 Island Perimeter, 733 Flood Fill.
