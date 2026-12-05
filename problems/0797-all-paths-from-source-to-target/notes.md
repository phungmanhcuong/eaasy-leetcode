## The task

Given a directed **acyclic** graph with nodes `0 … n − 1` as adjacency lists, return all paths from node 0 to
node `n − 1`, in any order.

## Background

**Enumerating paths is backtracking.** Keep the current path in one list. At a node, for each outgoing edge:
append the neighbour, recurse, remove it again. When the target is reached, record a **copy** of the path (the
list itself will be modified by the continuing search: storing a reference is the classic bug).

**No visited set.** This is unlike ordinary graph traversal, where each node is processed once:

- the graph is **acyclic**, so a path can never revisit a node and the search always terminates;
- a node must be allowed on **many** paths (`0 → 1 → 3` and `0 → 2 → 3` both pass through 3): marking nodes
  as visited would lose paths.

In a general graph (with cycles), "all simple paths" needs an *on the current path* marker that is set on
entry and cleared on exit: the same append / undo discipline.

**Cost.** The number of paths can be exponential: in the complete DAG (an edge `i → j` for every `i < j`)
there are `2^(n−2)` paths, each of length up to `n`. No algorithm can do better than output size; n ≤ 15 here.

**If only the *number* of paths were asked,** a DP over the topological order would do it in O(V + E):
`paths[v] = Σ paths[u]` over predecessors. Enumerate only when the paths themselves are required.

**The BFS variant** keeps a queue of partial paths and extends each by one node; it stores all partial paths
at once (more memory) and needs no undo, since every path is a separate list.

## Approaches

### 1. Depth-first search with one shared path: append, recurse, remove

**Complexity.** O(number of paths × n) time, O(n) extra space.

**Choose it when** asked this question.

<!-- code: dfs_backtracking -->

### 2. Queue of partial paths, each extended by every next node

**Complexity.** The same time, memory proportional to all partial paths.

**Choose it when** an iterative version is wanted.

<!-- code: bfs_of_partial_paths -->

## The general form

*Enumerate all solutions by extending a partial one and undoing: backtracking.*

- 797 All Paths From Source to Target (paths in a DAG).
- 257 Binary Tree Paths, 113 Path Sum II (root-to-leaf paths).
- 78 Subsets, 46 Permutations, 39 Combination Sum (choices instead of edges).
- 332 Reconstruct Itinerary (use every edge once).
- 62 Unique Paths, 1976 (when only the count is needed: DP).

## Edge cases

- No path at all (empty result).
- A direct edge from 0 to the target alongside longer paths.
- Dead-end nodes.
- A node shared by many paths (no visited set).

## Related problems

- 113 Path Sum II, 257 Binary Tree Paths, 78 Subsets, 207 Course Schedule.
