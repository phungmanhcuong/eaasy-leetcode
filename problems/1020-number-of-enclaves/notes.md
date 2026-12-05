## The task

In a binary grid (1 = land), count the land cells from which it is **impossible to walk off the grid** by
moving between 4-adjacent land cells.

## Background

**Invert the question.** "Cannot reach the border" is hard to test cell by cell; "can reach the border" is a
single flood fill **started from the border**:

1. take every land cell on the boundary as a source;
2. flood-fill through adjacent land (DFS / BFS / union-find with a virtual "border" node);
3. the answer is the number of land cells **not** reached.

Each cell is visited once: O(rows · cols).

**Why from the border, not from each cell.** Starting a search from every land cell would repeat work
(O((rows · cols)²) in the worst case); reachability *to* a set equals reachability *from* that set in an
undirected graph, so one multi-source search answers all cells.

**Stack depth.** An island may contain 250,000 cells: use an explicit stack or queue.

**The same "fill from the border, then look at the rest" move:** 130 (surrounded regions: flip the
unreached `O`s), 1254 (closed islands: count islands, not cells), 417 (Pacific Atlantic: fill inwards from
each ocean), 2812.

## Approaches

### 1. Flood-fill every land cell connected to the border, then count the land that remains

**Complexity.** O(rows · cols) time and space.

<!-- code: sink_border_land -->

## The general form

*Cells (not) connected to the boundary: multi-source search from the boundary.*

- 1020 Number of Enclaves (count enclosed cells).
- 130 Surrounded Regions (capture enclosed regions).
- 1254 Number of Closed Islands (count enclosed components).
- 417 Pacific Atlantic Water Flow.
- 200 Number of Islands, 695 Max Area of Island.

## Edge cases

- No land, or only land (0).
- A single row or column (everything is on the border).
- Diagonal neighbours (do not connect).
- Several enclosed islands and one coastal island.

## Related problems

- 130 Surrounded Regions, 1254, 417, 200 Number of Islands.
