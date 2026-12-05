## The task

For each query `q`, start at the top-left cell. You can enter cells whose value is strictly less than `q`, moving up,
down, left or right. You score a point for each cell you visit for the first time. Return the points for each query.

## Background

**A bigger query reaches everything a smaller one does, and more.** So answer queries from small to large and let the
reached area grow, instead of starting over each time.

**Grow cheapest first.** Keep the cells on the border of the reached area in a min-heap. For a query `q`, keep taking the
smallest border cell while it is below `q`, adding its neighbours to the border. The number of cells taken so far is the
answer.

## Approaches

### 1. Answer queries from small to large: keep a min-heap of the border cells and, for each query, keep taking cells smaller than it; the number of cells taken so far is the answer

**Complexity.** O(m · n · log(m · n) + q log q).

<!-- code: grow_the_flood -->

## The general form

*Many threshold queries over a region that grows with the threshold: sort the queries and grow once.*

- 2503 Maximum Number of Points From Grid Queries.
- 778 Swim in Rising Water.

## Edge cases

- A query no bigger than the start cell (0).

## Related problems

- 778.
