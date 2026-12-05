## The task

In a tree, some nodes are restricted (node 0 is not). Count the nodes reachable from node 0 without visiting a restricted
node.

## Background

**BFS that treats restricted nodes as walls.** Marking them as visited from the start is the simplest way.

## Approaches

### 1. BFS from node 0, never stepping onto a restricted node; count the nodes reached

**Complexity.** O(n).

<!-- code: bfs_skip_restricted -->

## The general form

*Reachability with forbidden nodes: mark them visited before the search.*

- 2368 Reachable Nodes With Restrictions.
- 1971 Find if Path Exists in Graph.

## Edge cases

- Every neighbour of 0 is restricted (1).

## Related problems

- 1971.
