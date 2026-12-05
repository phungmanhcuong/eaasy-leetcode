## The task

Each node of a tree has a colour, 0 or 1. Toggling an edge flips the colours of both its ends. Return the edges to toggle (fewest possible, in increasing
order) that turn `start` into `target`, or `[-1]` if impossible.

## Background

**Each edge at most once.** Toggling an edge twice changes nothing, so a shortest answer uses each edge 0 or 1 times.

**The answer is forced.** Look at the edge above a node `v`. Every other edge either stays inside `v`'s subtree (flipping two nodes there) or stays
outside. So the edge above `v` must be used exactly when `v`'s subtree has an odd number of nodes that need flipping. Going from the leaves up decides
every edge. If the whole tree needs an odd number of flips, it cannot be done (each toggle flips two nodes).

## Approaches

### 1. Toggling an edge twice does nothing, so each edge is used at most once; the edge above a node must be used exactly when its subtree holds an odd number of nodes that need flipping; this fixes the answer, and it is impossible if the whole tree has an odd count

**Complexity.** O(n) plus sorting the answer.

<!-- code: subtree_parity -->

## The general form

*Pair operations on a tree: decide each edge from the parity of its subtree, from the leaves up.*

- 3812 Minimum Edge Toggles on a Tree.
- 2440 Create Components With Same Value.

## Edge cases

- Nothing to change (empty list).
- An odd number of nodes to flip (`[-1]`).

## Related problems

- 2440.
