## The task

A directed graph has no cycles. For every node, list all its ancestors (nodes that can reach it) in increasing order.

## Background

**Push each node down instead of looking up.** From node `a`, walk everything it can reach; `a` is an ancestor of each
of those nodes. Doing this for `a = 0, 1, 2, …` in order adds ancestors in increasing order, so no sorting is needed.

With at most 1,000 nodes and 2,000 edges, one walk per node is fast enough.

## Approaches

### 1. For each node in increasing order, walk everything it can reach and add it as an ancestor there; going in order keeps every list sorted

**Complexity.** O(n · (n + E)).

<!-- code: push_down_from_each -->

## The general form

*Reachability for every pair: search from each node.*

- 2192 All Ancestors of a Node in a Directed Acyclic Graph.
- 1462 Course Schedule IV.

## Edge cases

- Nodes with no ancestors.

## Related problems

- 1462.
