## The task

In a grid, 0 is empty, 1 a fresh orange and 2 a rotten one. Every minute, each fresh orange 4-adjacent to a
rotten one becomes rotten. Return the number of minutes until no fresh orange remains, or −1 if that never
happens.

## Background

**Simultaneous spreading from several sources = multi-source BFS.** Put **all** rotten oranges in the queue
at time 0. Processing the queue level by level, level `t` contains exactly the oranges that rot at minute
`t`. The answer is the number of levels needed, which equals the largest distance from any fresh orange to
its nearest rotten one.

**Two counters decide the result.**

- `fresh`: decremented whenever an orange rots; if it is still positive when the queue runs dry, some orange
  is unreachable: −1.
- `minutes`: incremented once per level **that has work to do**. Looping only while `fresh > 0` avoids the
  off-by-one of counting a final empty level.

**Special cases fall out.** No fresh oranges at the start: 0, even when there is no rotten orange at all.

**Why not simulate minute by minute over the whole grid.** That is O((rows · cols)²) in the worst case; BFS
touches each cell once.

**The multi-source idea** (a virtual super-source joined to all sources) is shared by 542 (01 matrix), 1162
(as far from land as possible), 286 (walls and gates), 934 (shortest bridge), 2812.

## Approaches

### 1. BFS from all rotten oranges at once; each level is one minute; count the fresh oranges still left

**Complexity.** O(rows · cols) time and space.

<!-- code: multi_source_bfs -->

## The general form

See [problem 934](../0934-shortest-bridge/README.md): distances from a set of sources.

- 994 Rotting Oranges (time until everything is reached).
- 542 01 Matrix, 1162 As Far from Land as Possible.
- 286 Walls and Gates, 1765 Map of Highest Peak.
- 2101 Detonate the Maximum Bombs (spread along directed edges).

## Edge cases

- No fresh oranges (0), with or without rotten ones.
- Fresh oranges but nothing rotten (−1).
- A fresh orange cut off by empty cells (−1).
- Several sources meeting in the middle.

## Related problems

- 542 01 Matrix, 934 Shortest Bridge, 200 Number of Islands.
