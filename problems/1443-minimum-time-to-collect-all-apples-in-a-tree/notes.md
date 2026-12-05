## The task

A tree with `n` vertices; some hold apples. Starting at vertex 0, walk along edges (1 second each) to collect
every apple and come back to vertex 0. Return the shortest time.

## Background

**Which edges must be used?** An edge from a parent down to `v` is needed exactly when the subtree under `v`
contains an apple. Every needed edge is walked twice (down and back up); other edges never.

So: answer = 2 × (number of vertices `v ≠ 0` whose subtree has an apple).

**Compute it bottom-up.** Visit children before parents. If `v` has an apple or a child marked "needed",
mark `v` as needed and add 2.

**The edges are not given parent-first.** Build an undirected adjacency list and find the parents with a
walk from vertex 0 (example 4).

**Related:** 979 (moves along edges), 2440, 834.

## Approaches

### 1. An edge must be walked (twice) iff the subtree below it holds an apple; count those edges with a post-order pass

**Complexity.** O(n) time and space.

<!-- code: needed_edges -->

## The general form

*Which edges must a tour use? Those whose subtree contains a target.*

- 1443 Minimum Time to Collect All Apples in a Tree.
- 2440 Create Components With Same Value.
- 979 Distribute Coins in Binary Tree.

## Edge cases

- No apples (0).
- Only the root has an apple (0).
- Edges listed child first.

## Related problems

- 979, 2440.
