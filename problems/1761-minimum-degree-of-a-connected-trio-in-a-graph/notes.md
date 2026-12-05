## The task

A *trio* is three nodes that are all linked to each other. Its degree is the number of edges that connect a
trio node to a node **outside** the trio. Return the smallest trio degree, or −1 if there is no trio.

## Background

**Find every triangle.** For each edge `(u, v)`, every node `w` linked to both closes a triangle. With an
adjacency table, each check is O(1).

**The degree of a trio.** Add the three nodes' degrees and subtract the edges inside the trio: each of the
three inside edges is counted twice, so subtract 6.

## Approaches

### 1. For every edge (u, v) and every third node w linked to both, the trio's degree is deg(u) + deg(v) + deg(w) - 6; keep the smallest

**Complexity.** O(E · n) time, O(n²) space.

<!-- code: triangles_by_edge -->

## The general form

*Count or score triangles: for each edge, look at the common neighbours of its two ends.*

- 1761 Minimum Degree of a Connected Trio in a Graph.
- 1615 Maximal Network Rank.

## Edge cases

- No triangle (−1).
- A triangle with no outside edges (0).

## Related problems

- 1615.
