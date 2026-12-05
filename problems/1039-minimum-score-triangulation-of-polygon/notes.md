## The task

A convex polygon has a value on each vertex (given in order). Triangulate it; the score of a triangle is the
product of its three vertex values. Return the minimum total score.

## Background

**Which decision splits the problem?** Fix one side of the polygon, say the edge between vertex `i` and
vertex `j`. In any triangulation this edge belongs to **exactly one triangle**, whose third corner is some
vertex `k` between them. That triangle cuts the polygon into two smaller polygons, on the vertices
`i … k` and `k … j`, which are triangulated independently:

```text
cost[i][j] = min over i < k < j of  cost[i][k] + cost[k][j] + v[i] · v[k] · v[j]
cost[i][i+1] = 0                    (an edge is not a polygon)
```

The sub-polygons are described by **contiguous ranges** of vertices: an interval DP with O(n²) states and
O(n) choices each.

**Order of computation.** By increasing gap `j − i`, or top-down with memoisation.

**This is matrix-chain multiplication.** Multiplying matrices of sizes `v₀×v₁, v₁×v₂, …` costs
`v[i]·v[k]·v[j]` for the final product of a range: the same recurrence. Triangulations of a polygon,
parenthesisations of a product and binary trees with given leaves are all counted by the Catalan numbers.

**Greedy does not work.** "Always cut off the cheapest ear" or "fan from the smallest vertex" fail on some
inputs; the DP is needed.

**Interval-DP checklist** (see [problem 1000](../1000-minimum-cost-to-merge-stones/README.md)): choose the
**last** (or the one **distinguished**) operation so that both sides become independent sub-intervals: 312
(the last balloon), 1547 (the first cut), 375, 1130.

## Approaches

### 1. Interval DP: the edge (i, j) belongs to exactly one triangle; try every apex k between them

**Complexity.** O(n³) time, O(n²) space.

**Choose it when** asked this question.

<!-- code: interval_dp -->

### 2. The same recurrence with memoised recursion

**Complexity.** O(n³) time, O(n²) space.

<!-- code: memo_top_down -->

## The general form

See the table in [problem 1000](../1000-minimum-cost-to-merge-stones/README.md).

- 1039 Minimum Score Triangulation of Polygon.
- 312 Burst Balloons (the same product structure, maximised).
- 1130 Minimum Cost Tree From Leaf Values.
- 1547 Minimum Cost to Cut a Stick.
- 96 Unique Binary Search Trees (counting: Catalan numbers).

## Edge cases

- A triangle (one product).
- A quadrilateral (the cheaper of two diagonals).
- Equal values (all triangulations cost the same).

## Related problems

- 312 Burst Balloons, 1130, 1547, 1000.
