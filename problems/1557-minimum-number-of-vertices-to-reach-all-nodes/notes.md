## The task

In a directed graph with no cycles, find the smallest set of starting nodes from which every node can be
reached.

## Background

**Nodes with no incoming edge must be in the set**: nothing else can reach them.

**And they are enough.** Take any other node and walk backwards along incoming edges. Since there are no
cycles, the walk must stop, and it can only stop at a node with no incoming edge. So every node is reachable
from one of them.

## Approaches

### 1. Nodes with no incoming edge must be chosen, and from them every other node can be reached

**Complexity.** O(n + E).

<!-- code: no_incoming -->

## The general form

*Starting points of a graph with no cycles: the nodes with in-degree 0.*

- 1557 Minimum Number of Vertices to Reach All Nodes.
- 207 Course Schedule (topological order starts from them).
- 997 Find the Town Judge.

## Edge cases

- A single chain (one start).

## Related problems

- 207, 997.
