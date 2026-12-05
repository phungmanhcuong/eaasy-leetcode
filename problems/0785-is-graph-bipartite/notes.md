## The task

An undirected graph is given as adjacency lists. Decide whether it is **bipartite**: its nodes can be split
into two sets so that every edge joins nodes from different sets.

## Background

**Bipartite ⇔ 2-colourable ⇔ no cycle of odd length.** The three statements are equivalent; the algorithm
tries to build the colouring and fails exactly when an odd cycle exists.

**Two-colouring by traversal.** Pick any uncoloured node, give it colour 1, and propagate: every neighbour
gets the opposite colour. Within one connected component the colouring is **forced** (up to swapping the two
colours), so there is nothing to choose and nothing to backtrack: if a neighbour already has the **same**
colour as the current node, no valid colouring exists.

**Do not forget the other components.** The graph may be disconnected: start a new traversal from every node
that is still uncoloured. Forgetting the outer loop is the standard mistake (the eighth test hides the odd
cycle in the second component).

BFS and DFS are interchangeable here. With BFS the colours are the parities of the distances from the start;
a conflict is an edge between two nodes at distances of equal parity: an odd cycle.

**Union-find formulation.** For each node `u`, all its neighbours must be on the **same** side (the side
opposite to `u`): union them together. If at any point `u` is in the same set as one of its neighbours, the
graph is not bipartite. This variant handles edges arriving one at a time; storing parity alongside the parent
pointers ("weighted" union-find) gives the same in a single structure (problems 886, 399, 2493).

**Where it appears.** "Split into two groups such that no enemies share a group" (886), "can the constraints
`a ≠ b` be satisfied with two values", scheduling into two shifts, checking whether a grid graph or a tree is
involved (trees and even cycles are always bipartite).

## Approaches

### 1. Colour each component by BFS with alternating colours; an edge joining equal colours refutes bipartiteness

**Complexity.** O(V + E) time, O(V) space.

**Choose it when** asked this question.

<!-- code: bfs_two_colouring -->

### 2. Union all neighbours of each node (they must share a side); a node in the same set as a neighbour is a contradiction

**Complexity.** O((V + E)·α(V)) time, O(V) space.

**Choose it when** edges arrive incrementally.

<!-- code: union_find_neighbours -->

## The general form

*Two groups with "must differ" constraints: two-colouring.*

- 785 Is Graph Bipartite?
- 886 Possible Bipartition (dislikes as edges).
- 1042 Flower Planting With No Adjacent (four colours, degree ≤ 3: greedy).
- 2493 Divide Nodes Into the Maximum Number of Groups (bipartite check + BFS depths).
- 990 Satisfiability of Equality Equations (equalities by union-find, then check inequalities).

## Edge cases

- Disconnected graphs (every component must be checked).
- Isolated nodes; a graph with no edges (bipartite).
- Odd cycles (triangle, pentagon) versus even cycles.

## Related problems

- 886 Possible Bipartition, 207 Course Schedule, 2493, 990.
