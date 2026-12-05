## The task

A graph has three kinds of edges: type 1 only Alice can use, type 2 only Bob can use, type 3 both can use.
Remove as many edges as possible while both Alice and Bob can still travel between every pair of nodes.
Return how many can be removed, or −1 if they cannot both reach everything even with all edges.

## Background

**Keep as few edges as possible.** Each person needs a spanning tree: `n − 1` edges that connect everything.

**Use shared edges first.** One type-3 edge can do the job of a type-1 edge **and** a type-2 edge at the same
time. So add all the type-3 edges first (to both people's union-finds), keeping only the ones that join
something new for at least one of them. Then add each person's own edges.

**An edge that joins nothing new can be removed.** Union-find tells us that: if both ends are already
connected, the edge is extra.

**At the end**, both people must have exactly one connected part; otherwise return −1. The answer is
`total edges − edges kept`.

**Related:** 684, 1584 (Kruskal), 1489.

## Approaches

### 1. Add the edges both people can use first (one union-find for each person), then each person's own edges; every edge that joins nothing new can be removed

**Complexity.** O(E · α(n)) time, O(n) space.

<!-- code: shared_first -->

## The general form

*Fewest edges that keep a graph connected: union-find, and use the most useful edges first.*

- 1579 Remove Max Number of Edges to Keep Graph Fully Traversable.
- 1584 Min Cost to Connect All Points.
- 684 Redundant Connection.

## Edge cases

- Not connected for one person (−1).
- Parallel edges of all three types.

## Related problems

- 1584, 684.
