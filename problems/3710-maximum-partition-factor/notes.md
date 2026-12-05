## The task

Split the points into two groups. The *partition factor* is the smallest Manhattan distance between two points in the same group. Make it as large as
possible and return it (with only two points, return 0).

## Background

**Binary search the answer `d`.** To make every same-group distance at least `d`, every pair closer than `d` must be in different groups.

**That is a two-colouring.** Draw an edge between every pair closer than `d`. The split works exactly when this graph can be coloured with two
colours so that every edge joins different colours (BFS checks it). A larger `d` adds edges, so it only gets harder. The best `d` is one of the
pairwise distances.

## Approaches

### 1. Binary search the answer d among the pairwise distances; every pair closer than d must go to different groups, which is possible exactly when that 'too close' graph can be two-coloured; the largest d that works is the answer

**Complexity.** O(n² log n).

<!-- code: search_with_two_colours -->

## The general form

*"Split into two groups to maximise the smallest distance inside a group": binary search plus a bipartite check.*

- 3710 Maximum Partition Factor.
- 886 Possible Bipartition.

## Edge cases

- Two points (0).

## Related problems

- 886.
