## The task

`isConnected` is an `n × n` matrix: `isConnected[i][j] = 1` means cities `i` and `j` are directly connected. A
*province* is a group of cities connected directly or indirectly. Return the number of provinces.

## Background

**Counting connected components** of an undirected graph, here given as an **adjacency matrix**. Two classic
methods; both should be at one's fingertips.

**1. Traversal.** Loop over all cities; each one that has not been visited yet starts a new component, and a
DFS or BFS from it marks everything reachable. The number of traversals started is the number of components.
With a matrix, finding the neighbours of a city means scanning its row: O(n) per city, **O(n²)** in total
(with adjacency lists it would be O(V + E)).

This is problem 200 (Number of Islands) on an explicit graph instead of a grid: do not confuse the two input
formats. Here the matrix is not a map; cell `(i, j)` describes an **edge**, not a place.

**2. Union-find (disjoint set union).** Start with `n` singleton groups. For every connection, **unite** the two
groups; each successful union reduces the number of groups by one. The structure:

- `parent[x]`: a link towards the representative of `x`'s group;
- `find(x)`: follow links to the representative, shortening the path on the way (*path compression*);
- `union(a, b)`: link one representative to the other (optionally *by size or rank*).

With both optimisations a sequence of operations costs nearly O(1) each (the inverse Ackermann function).

**When to prefer which.** For a static graph either works. Union-find is the tool when edges **arrive over
time** and connectivity is asked in between (305 Number of Islands II, 684 Redundant Connection, 1319), or when
only "same group?" matters; traversal is the tool when paths, distances or the order of visiting matter.

## Approaches

### 1. Depth-first search from every unvisited city

**Complexity.** O(n²) time (every row of the matrix is scanned once), O(n) space.

**Choose it when** asked this question.

<!-- code: dfs_components -->

### 2. Union-find: merge the two cities of every connection

**Complexity.** O(n²) pairs, each with near-constant union-find work; O(n) space.

**Choose it when** connections are added incrementally, or to show the structure.

<!-- code: union_find -->

## The general form

*Connected components:*

| Problem | Graph given as | Typical tool |
|---|---|---|
| 547 Number of Provinces | adjacency matrix | DFS or union-find |
| 200 Number of Islands | grid of cells | flood fill |
| 323 Number of Connected Components | edge list | union-find |
| 684 Redundant Connection | edges in order | union-find (first edge inside one group) |
| 1319 Number of Operations to Make Network Connected | edge list | components − 1, if enough edges |
| 721 Accounts Merge, 990 | implicit equalities | union-find |

## Edge cases

- A single city.
- No connections besides the diagonal (n provinces).
- Indirect connections through a chain.
- Everything connected.

## Related problems

- 200 Number of Islands, 323 Number of Connected Components in an Undirected Graph, 684 Redundant Connection,
  1319.
