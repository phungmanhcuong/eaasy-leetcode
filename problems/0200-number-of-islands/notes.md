## The task

A grid holds `'1'` (land) and `'0'` (water). An island is a group of land cells connected up, down, left or
right. Return the number of islands.

## Background

**Counting connected components.** Treat every land cell as a node and join neighbouring land cells. An island is
a connected component of that graph, and the standard way to count components is:

```text
for every node:
    if it has not been visited:
        count += 1
        visit everything reachable from it          (flood fill)
```

Each search marks one whole component, so the number of searches started is the number of components. The total
work is linear: every cell is marked once.

**Three decisions inside that template.**

1. **How to search.** Depth-first (a stack or recursion) or breadth-first (a queue): for reachability the order
   does not matter. Recursion is the shortest to write but its depth can reach the number of cells (300 × 300 =
   90 000 here), beyond Python's default limit and risky for Java's stack; an explicit stack or queue avoids
   that. BFS keeps the frontier small (about the grid's shorter side), DFS can hold a long path.
2. **How to mark.** Overwrite the cell ("sink" the island) or keep a separate `seen` array. Overwriting saves
   memory and destroys the input; say which you choose.
3. **When to mark.** Mark a cell **when it is added** to the stack or queue, not when it is taken out. Otherwise
   the same cell can be added several times by different neighbours, which wastes time and, in BFS on large open
   areas, a great deal of memory.

**Union-find** takes the other view: start with every land cell as its own island and merge neighbours; every
successful merge reduces the count by one. It needs only "down" and "right" checks per cell (each adjacent pair
once). It is the method to use when land **appears over time** and the count is asked after each addition (305
Number of Islands II), where re-running a flood fill each time would be too slow.

## Approaches

### 1. Flood fill with an explicit stack, sinking each island

**Complexity.** O(m·n) time. The stack can hold O(m·n) cells in the worst case. The input grid is modified.

**Choose it when** asked this question.

<!-- code: flood_fill_stack -->

### 2. Breadth-first flood fill

**Complexity.** O(m·n) time; the queue stays near O(min(m, n)); a `seen` array keeps the input intact.

**Choose it when** the grid must not be changed, or distances matter (BFS gives them for free).

<!-- code: bfs -->

### 3. Union-find over land cells

**Complexity.** O(m·n·α(m·n)) time, O(m·n) memory.

**Choose it when** cells are added online, or components must be merged across batches.

<!-- code: union_find -->

## The general form

*Connected components on a grid or graph:* the count-and-flood template with a different payload.

| Problem | Per component |
|---|---|
| 200 Number of Islands | count it |
| 695 Max Area of Island | its size |
| 463 Island Perimeter | its border length (no search needed: count edges) |
| 694 Number of Distinct Islands | its shape, as a canonical signature |
| 130 Surrounded Regions, 1254 Number of Closed Islands | whether it touches the border |
| 827 Making A Large Island | label components, then try each water cell |
| 547 Number of Provinces, 323 Number of Connected Components | the same on an adjacency matrix / edge list |
| 305 Number of Islands II | union-find, online |

## Edge cases

- All water (0) and all land (1).
- Diagonal neighbours are not connected.
- A single row or column.
- A large solid block (the worst case for recursion depth and for marking late).

## Related problems

- 695 Max Area of Island, 130 Surrounded Regions, 547 Number of Provinces, 305 Number of Islands II, 733 Flood
  Fill.
