## The task

A binary tree with `n` nodes holds `n` coins in total (`node.val` coins per node). One move transfers one
coin between a node and its parent or child. Return the minimum number of moves after which every node has
exactly one coin.

## Background

**Count the traffic over each edge.** Cut the edge between a node and its parent. The subtree below has `k`
nodes and `c` coins; in the end it must hold exactly `k`. So exactly `|c − k|` coins must cross this edge (out
if positive, in if negative), no matter how the moves are organised, and no more are ever needed:

```text
moves = Σ over all edges of |coins(subtree) − nodes(subtree)|
```

**Post-order computation.** Define `excess(node) = coins − nodes` of its subtree:

```text
excess(node) = node.val − 1 + excess(left) + excess(right)
moves += |excess(left)| + |excess(right)|
```

A negative excess is a "debt" that flows the other way; the absolute value counts the moves either way. The
root's excess is 0 (total coins = total nodes).

**Why this is the minimum and achievable.** Lower bound: each edge must carry at least its imbalance.
Achievable: resolve subtrees bottom-up, sending each surplus coin straight towards its deficit; no coin ever
crosses an edge in both directions.

**"Flow on tree edges = imbalance of the subtree"** is a recurring argument: 2477 (fuel to reach the capital:
`ceil(size / seats)` cars per edge), 834 (sum of distances: each edge is crossed by `size · (n − size)`
pairs), 1617, 517 (super washing machines: the same on a line, with a twist).

## Approaches

### 1. Post-order: every subtree reports its excess (coins minus nodes); the moves over the edge to the parent are its absolute value

**Complexity.** O(n) time, O(h) space.

<!-- code: excess_per_subtree -->

## The general form

*Sum, over the edges of a tree, a quantity determined by the subtree below the edge:*

- 979 Distribute Coins in Binary Tree (|coins − nodes|).
- 2477 Minimum Fuel Cost to Report to the Capital (cars needed for the subtree).
- 834 Sum of Distances in Tree (pairs separated by the edge).
- 517 Super Washing Machines (a path instead of a tree; simultaneous moves).
- 968 Binary Tree Cameras (states passed upward).

## Edge cases

- Already one coin everywhere (0).
- All coins at the root or all at one leaf.
- Coins that must pass through the root from one side to the other.
- A single node.

## Related problems

- 2477, 834 Sum of Distances in Tree, 517 Super Washing Machines.
