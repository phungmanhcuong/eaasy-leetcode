## The task

For three given nodes `x`, `y`, `z` of a tree, a node is *special* if its distances to them, sorted as `a ≤ b ≤ c`, satisfy `a² + b² = c²`. Count the
special nodes.

## Background

**Three BFS runs** give every node's distances to `x`, `y` and `z`. Then check each node. A distance of 0 (the node is one of `x`, `y`, `z`) is allowed:
`(0, d, d)` works.

## Approaches

### 1. BFS from x, from y and from z to get every node's three distances; a node is special when the sorted distances a <= b <= c satisfy a^2 + b^2 = c^2

**Complexity.** O(n).

<!-- code: three_bfs -->

## The general form

*Distances to a few fixed nodes: one BFS from each.*

- 3820 Pythagorean Distance Nodes in a Tree.
- 2203 Minimum Weighted Subgraph With the Required Paths.

## Edge cases

- The target nodes themselves (a distance of 0).

## Related problems

- 2203.
