## The task

A camera on a tree node monitors the node, its parent and its children. Return the minimum number of cameras
needed to monitor every node. (A minimum dominating set on a tree.)

## Background

**Greedy from the leaves.** A leaf must be covered by itself or by its parent. A camera on the parent covers
everything the leaf's camera would (the leaf and the parent) and possibly more (the sibling, the
grandparent): **never put a camera on a leaf; put it on the leaf's parent.** Remove what is covered and
repeat. Implemented as a post-order traversal in which every node reports one of three states:

```text
NEEDS_COVER   not monitored yet (the parent has to take care of it)
HAS_CAMERA    a camera stands here
COVERED       monitored by a child's camera, no camera here
```

```text
a child NEEDS_COVER        → place a camera here            (state HAS_CAMERA)
else a child HAS_CAMERA    → this node is covered            (state COVERED)
else                       → wait for the parent             (state NEEDS_COVER)
absent child               → COVERED (asks for nothing, gives nothing)
```

The root has no parent: if it ends as `NEEDS_COVER`, add one camera.

**Why absent children count as COVERED.** They must not force a camera, and they provide none. With this
convention a leaf (two absent children) falls into the third rule: it waits for its parent, exactly the
greedy idea.

**The DP view (when greedy is not trusted).** Compute three costs per subtree: with a camera on its root;
root covered by a child; root uncovered but everything below covered. Combine children by taking minima
under the constraints. The same answer, and the template that still works when cameras have **different
costs** per node (the greedy does not).

**Family: tree problems where a choice at a node affects its neighbours.** 337 (house robber III: independent
set, two states), 979 (distribute coins), 1372, 2538.

## Approaches

### 1. Post-order with three states: a node gets a camera exactly when one of its children is still uncovered

**Complexity.** O(n) time, O(h) space.

**Choose it when** asked this question.

<!-- code: greedy_post_order -->

### 2. Tree DP with three costs per node: camera here, covered without a camera, or waiting to be covered by the parent

**Complexity.** O(n) time, O(h) space.

**Choose it when** a proof-free derivation is wanted, or costs vary per node.

<!-- code: tree_dp_three_costs -->

## The general form

*Tree DP with a small state per node describing its relation to parent and children:*

| Problem | States per node |
|---|---|
| 337 House Robber III (independent set) | taken / not taken |
| 968 Binary Tree Cameras (dominating set) | camera / covered / waiting |
| 979 Distribute Coins in Binary Tree | surplus passed to the parent |
| 124 Binary Tree Maximum Path Sum | best downward path |
| 2246 Longest Path With Different Adjacent Characters | best downward chain |

## Edge cases

- A single node (1).
- Chains (one camera per three nodes, placed on every third node from the bottom).
- The root left uncovered at the end.
- Leaves at different depths.

## Related problems

- 337 House Robber III, 979 Distribute Coins in Binary Tree, 124.
