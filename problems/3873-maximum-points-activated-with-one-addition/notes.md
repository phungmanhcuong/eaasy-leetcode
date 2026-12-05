## The task

Activating a point activates every point in its row and column, and so on. Add one new point (not on an existing spot) and activate it. Return the
most points that can end up active, counting the new one.

## Background

**Groups.** Points that share an x or a y, directly or through other points, all activate together. Union-find over the x values and y values finds
these groups.

**The new point joins two groups.** Put it at (an x of group A, a y of group B). It activates both groups. That spot is always free when A and B are
different (a point there would have merged them). With only one group, use a fresh y instead. So the answer is the two largest group sizes plus 1.

## Approaches

### 1. Points sharing a row or column end up in one group (union-find on the x and y values); the new point can join the column of one group with the row of another, so the answer is the two largest groups plus 1 (or the only group plus 1)

**Complexity.** O(n · α(n)).

<!-- code: join_two_biggest -->

## The general form

*Rows and columns as graph nodes: union-find on coordinates instead of points.*

- 3873 Maximum Points Activated with One Addition.
- 947 Most Stones Removed with Same Row or Column.

## Edge cases

- One group (its size + 1).

## Related problems

- 947.
