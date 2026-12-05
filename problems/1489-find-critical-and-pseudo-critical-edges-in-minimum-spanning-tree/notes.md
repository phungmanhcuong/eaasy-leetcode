## The task

A connected weighted graph has one or more *minimum spanning trees* (MSTs: cheapest ways to connect all
vertices). Return the edges that are in **every** MST (critical) and the edges that are in **some but not
all** MSTs (pseudo-critical), by their index.

## Background

**First, the cheapest total.** Kruskal's algorithm: sort edges from lightest to heaviest and add each edge
that joins two separate parts (a union-find tracks the parts). Call the total `best`.

**Test each edge.**

- **Critical:** build the MST **without** this edge. If the total gets bigger (or the graph falls apart),
  every MST needs this edge.
- **Pseudo-critical:** otherwise, build the MST **starting with** this edge forced in. If the total is still
  `best`, some MST uses it.
- Otherwise the edge is in no MST.

**Size.** At most 200 edges: about 400 runs of Kruskal, each nearly linear. Fast enough.

**Related MST problems:** 1584 (min cost to connect all points), 1135, 1168.

## Approaches

### 1. Find the MST weight; an edge is critical if leaving it out makes the MST heavier (or impossible); otherwise it is pseudo-critical if forcing it in keeps the MST weight

**Complexity.** O(E² · α(V)) after one sort.

<!-- code: kruskal_each_edge -->

## The general form

*"Is this item in every / some optimal solution?": rebuild the solution with the item banned, then forced.*

- 1489 Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree.
- 1584 Min Cost to Connect All Points.
- 1135 Connecting Cities With Minimum Cost.

## Edge cases

- The graph is already a tree (every edge is critical).
- All weights equal.
- A heavy extra edge (in no MST).

## Related problems

- 1584, 1135.
