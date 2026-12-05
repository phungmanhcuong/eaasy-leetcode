## The task

For every node of a tree with `n` nodes, return the sum of the distances from that node to all other nodes
(`n` up to 3 · 10⁴).

## Background

One BFS per node is O(n²): 9 · 10⁸ steps. The **rerooting technique** computes the answer for one root in
O(n) and then derives every other node's answer from its parent's in O(1).

**Pass 1 (bottom-up): one root.** Root the tree at node 0. For every node compute

```text
size[u] = number of nodes in u's subtree
down[u] = sum of distances from u to the nodes of its own subtree
        = Σ over children c of  (down[c] + size[c])          each node below c is one edge farther from u
```

`down[0]` is the full answer for the root.

**Pass 2 (top-down): move the root across an edge.** Suppose the answer for `p` is known and `u` is a child of
`p`. Moving the viewpoint from `p` to `u`:

- the `size[u]` nodes in `u`'s subtree each get **one closer**;
- the other `n − size[u]` nodes each get **one farther**.

```text
ans[u] = ans[p] − size[u] + (n − size[u])
```

Two linear passes: O(n).

**Rerooting in general.** *Compute a quantity for one root with a subtree DP, then express how it changes when
the root moves to a neighbour.* It applies whenever "the answer seen from node v" is wanted for all `v`:
310 (minimum height trees), 2581 (count the roots satisfying guesses), 2858 (edge reversals), 1245.

**Avoiding recursion.** A tree can be a path of 30 000 nodes: too deep for Python's default recursion limit.
Produce a BFS order from the root (every node after its parent); iterating it **backwards** processes children
before parents (pass 1), **forwards** parents before children (pass 2).

## Approaches

### 1. Subtree sizes and the answer for the root bottom-up, then move the root along each edge top-down

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: reroot_two_passes -->

### 2. A breadth-first search from every node

**Complexity.** O(n²) time (marked slow); the reference.

<!-- code: bfs_from_every_node -->

## The general form

*An answer per node that depends on the whole tree: subtree DP + rerooting.*

- 834 Sum of Distances in Tree.
- 310 Minimum Height Trees (height seen from every node).
- 2581 Count Number of Possible Root Nodes, 2858 Minimum Edge Reversals So Every Node Is Reachable.
- 2538 Difference Between Maximum and Minimum Price Sum.
- 543 Diameter of Binary Tree (one global quantity: a single pass suffices).

## Edge cases

- A single node (0).
- A path (deep recursion if written recursively).
- A star (the centre has the smallest sum).
- Edges listed in either direction.

## Related problems

- 310 Minimum Height Trees, 2581, 2858, 1245 Tree Diameter.
