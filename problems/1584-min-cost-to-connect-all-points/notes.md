## The task

Connect all points with links so that every point can reach every other one. A link between two points costs
their Manhattan distance `|x1 − x2| + |y1 − y2|`. Return the smallest total cost.

## Background

**This is a minimum spanning tree (MST).** Every pair of points could be linked, so the graph has about
`n² / 2` edges (500,000 for 1,000 points).

**Prim's algorithm grows one tree.** Start from any point. Repeatedly add the point outside the tree that has
the cheapest link to it. Keep, for every outside point, its cheapest link so far; after adding a point,
update the others with their distance to it.

**Without a heap.** With this many edges, simply scanning all points to find the closest one costs O(n) per
step, O(n²) in total, which is as fast as it gets for a full graph. Kruskal's algorithm would need to sort all
`n²` edges first.

**Related MST problems:** 1135, 1489, 1168.

## Approaches

### 1. Prim's algorithm without a heap: keep each point's cheapest link to the tree so far; repeatedly add the closest point and update the others

**Complexity.** O(n²) time, O(n) space.

<!-- code: prim_dense -->

## The general form

*Minimum spanning tree on a dense graph: Prim with a plain array.*

- 1584 Min Cost to Connect All Points.
- 1135 Connecting Cities With Minimum Cost.
- 1489 Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree.

## Edge cases

- One point (0).
- Large coordinates (distances up to 4 · 10⁶ still fit in 32 bits; the total stays below 2³¹ for these
  limits).

## Related problems

- 1135, 1489.
