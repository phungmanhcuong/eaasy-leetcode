## The task

A directed graph has red and blue edges (self-loops and parallel edges allowed). For every node return the
length of the shortest path from node 0 whose edge colours **alternate**, or −1.

## Background

**Add the constraint to the state.** Whether an edge may be used depends on the colour of the edge taken
just before. So a search state is not a node but a pair

```text
(node, colour of the last edge)
```

and the transitions from `(u, c)` are the edges out of `u` of the **other** colour. On this *layered* graph
(two copies of every node) the problem is an ordinary unweighted shortest-path problem: BFS.

**Start.** Node 0 with "last colour red" and with "last colour blue", both at distance 0, so the first edge
can be of either colour.

**Visited is per state, not per node.** A node may have to be visited twice, once arriving by a red edge
and once by a blue edge: the later arrival can be the one that allows the path to continue (case 5). A
plain per-node `visited` array gives wrong answers.

**Answer.** `min(dist[u][red], dist[u][blue])` over the states that were reached.

**The technique "BFS on (position, extra information)"** is one of the most reusable ideas in graph
search: 1293 (remaining obstacle eliminations), 864 (keys held), 847 (set of visited nodes), 787 (stops
used), 1654 (whether the last jump was backward), 2290.

## Approaches

### 1. BFS over (node, colour of the last edge): the next edge must have the other colour

**Complexity.** O(n + e) time and space.

<!-- code: bfs_node_and_colour -->

## The general form

*Shortest path with a rule that depends on the previous step: BFS on an expanded state.*

- 1129 Shortest Path with Alternating Colors (last edge colour).
- 1654 Minimum Jumps to Reach Home (last move direction).
- 1293 Shortest Path in a Grid with Obstacles Elimination (budget left).
- 864 Shortest Path to Get All Keys (keys collected).
- 787 Cheapest Flights Within K Stops (edges used).

## Edge cases

- Unreachable nodes (−1).
- A node reachable only by repeating a colour (−1).
- Self-loops used to switch colour.
- Parallel red and blue edges.

## Related problems

- 1654, 1293, 864, 847.
