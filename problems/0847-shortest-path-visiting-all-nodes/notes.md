## The task

In an undirected connected graph with at most 12 nodes, return the length of the shortest walk that visits
**every node**. The walk may start and end anywhere and may reuse nodes and edges.

## Background

**Why plain BFS on nodes is not enough.** A shortest walk may pass through a node several times (the centre of
a star). "Visited" must therefore mean something richer than "this node was seen".

**Expand the state: (current node, set of nodes visited so far).** Encode the set as a bitmask. A move along
an edge goes from `(u, mask)` to `(v, mask | 1 << v)`. In this **state graph** every edge costs 1, so BFS
finds the shortest route to any state with `mask = all ones`:

- start from **all** `(v, {v})` at once (multi-source BFS): the walk may begin anywhere;
- a state is processed once; the same node may be re-entered with a different mask;
- at most `n · 2ⁿ = 12 · 4096` states.

**The travelling-salesman view.** Because revisits are free of special rules, the walk can be seen as visiting
the nodes in some **order**, travelling between consecutive ones along shortest paths. So:

1. all-pairs shortest distances (Floyd-Warshall, or a BFS from each node);
2. Held-Karp DP: `best[mask][v]` = shortest way to have the set `mask` as stops and stand on `v`;
   `best[mask | w][w] = min(best[mask][v] + dist[v][w])`.

O(2ⁿ · n²): the classic exact algorithm for small TSP instances (943 shortest superstring, 1125, 1349 use the
same subset DP).

**Pattern.** *When a walk's legality or cost depends on what has been collected so far, add the collection to
the state*: keys (864), obstacles removed (1293), stops used (787), nodes visited (this problem).

## Approaches

### 1. Breadth-first search over (current node, set of visited nodes), started from every node at once

**Complexity.** O(2ⁿ · n · degree) time, O(2ⁿ · n) space.

**Choose it when** asked this question.

<!-- code: bfs_node_and_mask -->

### 2. All-pairs shortest distances, then the travelling-salesman DP over subsets

**Complexity.** O(n³ + 2ⁿ · n²) time.

**Choose it when** edges are weighted.

<!-- code: tsp_dp_over_distances -->

## The general form

See the table in [problem 787](../0787-cheapest-flights-within-k-stops/README.md): shortest paths with an
extra state dimension.

- 847 Shortest Path Visiting All Nodes (visited set).
- 864 Shortest Path to Get All Keys (keys held).
- 943 Find the Shortest Superstring (TSP over strings).
- 1494 Parallel Courses II, 1125 Smallest Sufficient Team (subset DP).
- 1293 Shortest Path in a Grid with Obstacles Elimination.

## Edge cases

- A single node (0).
- A star (the centre is revisited).
- A path (start at one end: n − 1).
- A cycle (n − 1).

## Related problems

- 864 Shortest Path to Get All Keys, 943 Find the Shortest Superstring, 1293, 752.
