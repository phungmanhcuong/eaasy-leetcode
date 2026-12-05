## The task

Starting from pixel `(sr, sc)`, recolour with `color` the whole region of pixels connected to it horizontally
or vertically that share its original colour (the "bucket fill" of a paint program).

## Background

**The basic graph traversal on a grid.** Cells are nodes; edges join the four neighbours **of the same
original colour**. The task is to visit the connected component of the start cell and change every cell in it.
DFS and BFS are interchangeable: the order of visiting does not matter.

**Recolouring doubles as the "visited" mark.** A cell that has been recoloured no longer has the old colour, so
the test `image[r][c] == old` rejects it automatically. No separate visited array is needed.

**The one trap: `old == color`.** If the new colour equals the old one, recolouring changes nothing, the
"visited" mark does not exist, and the traversal runs forever (or overflows the stack). Return immediately in
that case: the image is already correct.

**Mark when adding, not when removing.** Recolour a cell at the moment it is pushed onto the stack or queue.
If it were recoloured only when popped, several neighbours could push the same cell before it is processed,
bloating the container.

**Recursion or explicit stack.** The recursive DFS is four lines; its depth can reach the number of cells
(2500 here, fine; a 1000 × 1000 image would overflow the default stacks). An explicit stack or a BFS queue has
no such limit.

This skeleton (start cell, neighbour loop with bounds check, a mark) is the base of all grid problems: counting
islands (200), areas (695), enclosed regions (130), shortest paths (BFS, 1091), multi-source BFS (994, 542).

## Approaches

### 1. Depth-first fill with an explicit stack; recolouring marks a cell as visited

**Complexity.** O(m·n) time and space in the worst case.

**Choose it when** asked this question.

<!-- code: dfs_stack -->

### 2. Breadth-first fill with a queue

**Complexity.** O(m·n) time and space.

**Choose it when** distances from the start will be needed next.

<!-- code: bfs_queue -->

## The general form

See the component table in [problem 695](../0695-max-area-of-island/README.md).

- 733 Flood Fill (one component, recolour).
- 200 Number of Islands, 695 Max Area of Island (all components).
- 130 Surrounded Regions, 1020 Number of Enclaves (fill from the border first).
- 1034 Coloring A Border (only the cells on the component's edge).
- 994 Rotting Oranges, 542 01 Matrix (BFS by layers from many sources).

## Edge cases

- The new colour equals the old colour (return at once).
- A single pixel; a region that is the whole image.
- Cells of the same colour that touch only diagonally (not filled).
- The new colour already present next to the region (those cells are not part of the traversal).

## Related problems

- 200 Number of Islands, 695 Max Area of Island, 130 Surrounded Regions, 1034 Coloring A Border.
