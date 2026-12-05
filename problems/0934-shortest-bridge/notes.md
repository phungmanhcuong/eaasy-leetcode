## The task

A binary grid contains **exactly two islands** (4-directionally connected groups of 1s). Return the smallest
number of 0s that must be flipped to 1 to connect them.

## Background

**The answer is the shortest water distance between the two islands**: the number of water cells on a
shortest 4-directional path from any cell of one island to any cell of the other.

**Step 1: identify one island.** Find any land cell and flood-fill (DFS or BFS) to mark the whole island.

**Step 2: multi-source BFS.** Put **all** cells of that island in the queue at distance 0 and expand level by
level through water. The first time an unvisited **land** cell is reached, it belongs to the other island and
the number of completed levels is the number of water cells crossed.

Why multi-source: the bridge may start at any cell of the island; seeding the queue with all of them is the
same as adding a virtual source connected to each at cost 0, and BFS then finds the shortest distance from
the *set*.

**Counting detail.** Level `k` of the BFS consists of water cells at distance `k` from the island. When a
cell popped at level `k` has a land neighbour of the other island, `k` water cells were flipped: return the
level counter **before** incrementing it.

**Stack depth.** The flood fill is written with an explicit stack (an island can have 10⁴ cells).

**Equivalent formula.** For 4-connected movement on an unobstructed grid the answer equals the minimum of
`|r₁ − r₂| + |c₁ − c₂| − 1` over cells of the two islands (paths may cross water freely): O(n⁴) in the worst
case, usable as a test reference.

## Approaches

### 1. Flood-fill one island, then BFS outwards from all its cells until the other island is touched

**Complexity.** O(n²) time and space.

<!-- code: mark_then_expand -->

## The general form

*Distance between regions of a grid: multi-source BFS from one region.*

- 934 Shortest Bridge (island to island).
- 542 01 Matrix, 1162 As Far from Land as Possible (every cell to the nearest source).
- 994 Rotting Oranges (time to reach everything).
- 286 Walls and Gates, 1765 Map of Highest Peak.
- 827 Making A Large Island (label islands, then combine).

## Edge cases

- Islands touching diagonally (one flip).
- An island enclosed by the other.
- Single-cell islands.
- The nearest pair of cells far from where the scan first finds land.

## Related problems

- 542 01 Matrix, 994 Rotting Oranges, 827 Making A Large Island, 200 Number of Islands.
