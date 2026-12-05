## The task

A binary tree has unique values `1 … n`. Flipping a node swaps its two subtrees. Return the values of a
smallest set of nodes to flip so that the **preorder** traversal equals `voyage`, or `[-1]` if impossible.

## Background

**Preorder leaves no freedom.** Walk the tree in preorder while reading `voyage` with one global index:

- the current node must equal `voyage[index]`; otherwise it is impossible (flips never change which node is
  visited first in a subtree: always its root);
- after the root, the next value must be the root of whichever subtree is visited first. If the **left child
  exists and is not** that value, the only option is to flip this node (visit the right subtree first);
  otherwise do not flip.

Each decision is **forced**, so the set of flips is unique and minimal, and a mismatch later means there is
no solution at all.

**Details.**

- With no left child, a flip changes nothing in the traversal: never flip.
- If the left child mismatches and there is no right child, the flip is recorded and the following comparison
  fails: the result is `[-1]`, as it should be.
- `index` cannot run past the end: tree and voyage have the same number of values.

**A shared index across the recursion** is the standard device for consuming a serialised traversal while
walking or building a tree: 105 / 106 (construct from traversals), 297 (deserialise), 1008 (BST from
preorder), 331.

## Approaches

### 1. Walk the tree in preorder alongside the voyage; flip a node when its left child is not the next expected value

**Complexity.** O(n) time, O(h) space.

<!-- code: preorder_with_index -->

## The general form

*Match or build a tree against a traversal sequence using one moving index:*

- 971 Flip Binary Tree To Match Preorder Traversal.
- 1008 Construct Binary Search Tree from Preorder Traversal.
- 105 Construct Binary Tree from Preorder and Inorder Traversal.
- 297 Serialize and Deserialize Binary Tree, 331 Verify Preorder Serialization.
- 951 Flip Equivalent Binary Trees (flips without a target order).

## Edge cases

- The root differs from `voyage[0]`.
- A node with a single child (no flip needed, or mismatch).
- Flips needed at several levels.
- A mismatch that appears only after an earlier flip.

## Related problems

- 951 Flip Equivalent Binary Trees, 1008, 105, 144 Binary Tree Preorder Traversal.
