## The task

In a directed graph, a *terminal* node has no outgoing edges. A node is *safe* if **every** path starting from
it ends at a terminal node. Return all safe nodes in ascending order.

## Background

**Safe means: cannot reach a cycle.** A walk that never enters a cycle must stop, and it can only stop at a
terminal node. So the unsafe nodes are exactly those on a cycle or with a path into one.

**Definition by induction, turned into an algorithm.**

```text
a node is safe  ⇔  all its out-neighbours are safe          (terminal nodes: vacuously)
```

This is Kahn's topological sort run **backwards**: instead of repeatedly removing nodes with no *incoming*
edges, remove nodes with no *outgoing* edges that still lead somewhere unknown.

1. Build the reversed adjacency lists and each node's out-degree.
2. Queue all terminal nodes (out-degree 0).
3. Pop a node, mark it safe, and decrement the out-degree of each predecessor; a predecessor whose count
   reaches 0 has only safe successors: queue it.

Nodes never queued sit on a cycle or lead into one. O(V + E).

**DFS with three colours.** The classic cycle detection (207 Course Schedule):

| State | Meaning |
|---|---|
| 0 | not visited |
| 1 | on the current DFS path |
| 2 | finished, safe |

Reaching a node in state 1 closes a cycle. A node becomes 2 only if all its successors are safe. A convenient
economy: a node found unsafe is simply **left in state 1** forever, so "state 1" also means "known unsafe",
and every node is processed once.

**Output order.** Collect the safe nodes by scanning the indices in order: already sorted.

## Approaches

### 1. Peel terminal nodes on the reversed graph: a node is safe when all its out-edges lead to safe nodes

**Complexity.** O(V + E) time and space.

**Choose it when** asked this question; no recursion.

<!-- code: reverse_topological -->

### 2. DFS with states unvisited / on the stack / safe; reaching a node on the stack means a cycle

**Complexity.** O(V + E) time, O(V) space.

**Choose it when** the three-colour DFS is the tool at hand.

<!-- code: dfs_three_colours -->

## The general form

*Which nodes are involved with cycles in a directed graph: topological peeling or coloured DFS.*

- 802 Find Eventual Safe States (nodes that cannot reach a cycle).
- 207 Course Schedule (is there any cycle), 210 (an order).
- 2360 Longest Cycle in a Graph, 2127 (functional graphs: peel, then measure cycles).
- 1059 All Paths from Source Lead to Destination.
- 310 Minimum Height Trees (peeling leaves of an undirected tree).

## Edge cases

- Self-loops (unsafe).
- A node with one edge to a terminal and one edge into a cycle (unsafe).
- A graph without edges (all safe); a graph that is one big cycle (none).

## Related problems

- 207 Course Schedule, 210 Course Schedule II, 2360 Longest Cycle in a Graph, 1059.
