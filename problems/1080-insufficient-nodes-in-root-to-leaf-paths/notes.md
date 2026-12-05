## The task

A node is *insufficient* if **every** root-to-leaf path through it has a sum strictly less than `limit`.
Delete all insufficient nodes and return the root of the resulting tree.

## Background

**Rephrase per node.** A node is kept iff **some** root-to-leaf path through it has sum `≥ limit`.

**Information flows both ways.**

- **Down:** the sum collected so far. Pass `limit − (sum above)` to the children as the amount still
  needed.
- **Up:** whether any leaf below satisfies the requirement. A recursive function that **returns the pruned
  subtree (or null)** carries this information by itself:

```text
prune(node, limit):
    leaf:        return node if node.val ≥ limit else null
    otherwise:   node.left  = prune(node.left,  limit − node.val)
                 node.right = prune(node.right, limit − node.val)
                 return node if a child remains else null
```

**The subtle point: leaves are defined in the original tree.** An inner node whose children are all deleted
must be deleted too; it must **not** be re-evaluated as a new leaf (its own value reaching the limit is
irrelevant: no original leaf below it qualifies). The structure above handles this because the leaf test is
made before any pruning.

**A node with one child** depends entirely on that child.

**Returning the (possibly null) new subtree root** is the idiom for all tree-deletion problems: 814 (binary
tree pruning), 1325 (delete leaves with a given value), 669 (trim a BST), 450 (delete a node), 1110 (delete
nodes and return the forest).

## Approaches

### 1. Pass the remaining limit down; a leaf survives if its value reaches it, an inner node survives if at least one child does

**Complexity.** O(n) time, O(h) space.

<!-- code: prune_post_order -->

## The general form

*Prune a tree bottom-up: each call returns the surviving subtree or null.*

- 1080 Insufficient Nodes in Root to Leaf Paths (by path sums).
- 814 Binary Tree Pruning (subtrees without a 1).
- 1325 Delete Leaves With a Given Value (cascading).
- 669 Trim a Binary Search Tree.
- 1110 Delete Nodes And Return Forest.

## Edge cases

- The root itself is removed (empty tree).
- Nothing is removed.
- A path sum exactly equal to the limit (kept: the condition is "strictly less").
- An inner node whose value alone reaches the limit but whose leaves all fail (removed).

## Related problems

- 814 Binary Tree Pruning, 1325, 112 Path Sum, 669.
