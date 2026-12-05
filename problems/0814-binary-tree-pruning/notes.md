## The task

In a binary tree of 0s and 1s, remove every subtree that does **not contain a 1**. Return the pruned tree
(possibly empty).

## Background

**A subtree property decides, so process children first (postorder).** "Does this subtree contain a 1?"
depends on the node and on both of its subtrees. Compute it bottom-up:

```text
prune(node):
    node.left  = prune(node.left)
    node.right = prune(node.right)
    if node.val == 0 and both children are now null:  return null
    return node
```

After the two recursive calls, a child that survived **does** contain a 1, so "contains a 1" for the current
node is simply `val == 1 or a child remains`. No separate boolean needs to be returned: *the returned pointer
is the answer* (null = "no 1 in there").

**The "return the new subtree" convention** again (669 trim, 450 delete, 701 insert): the parent assigns
whatever comes back, so removal needs no access to the parent and the root needs no special case (the whole
tree may vanish).

**Why not preorder.** A zero node cannot be judged before its descendants are known: a `0` with a `1` deep
below must stay. Leaves are removed first; removing them can turn their parents into removable leaves, and the
postorder handles this cascade in a single pass.

The same skeleton removes leaves with a target value (1325), deletes insufficient nodes on root-to-leaf paths
(1080), or drops subtrees by any bottom-up predicate.

## Approaches

### 1. Prune both children first; a node with value 0 and no remaining children disappears

**Complexity.** O(n) time, O(h) stack.

<!-- code: postorder_prune -->

## The general form

See [problem 669](../0669-trim-a-binary-search-tree/README.md): tree surgery by returning the new subtree root.

- 814 Binary Tree Pruning (subtrees without a 1).
- 1325 Delete Leaves With a Given Value (cascading leaf removal).
- 1080 Insufficient Nodes in Root to Leaf Paths.
- 669 Trim a Binary Search Tree (decided top-down by the BST order).
- 1110 Delete Nodes And Return Forest.

## Edge cases

- The whole tree is zeros (empty result).
- A zero that stays because of a 1 below it.
- A chain of zeros that disappears from the bottom up.
- A single node.

## Related problems

- 1325 Delete Leaves With a Given Value, 669 Trim a Binary Search Tree, 1080.
