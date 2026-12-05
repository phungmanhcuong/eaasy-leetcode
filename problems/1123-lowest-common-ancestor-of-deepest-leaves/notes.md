## The task

Return the **lowest common ancestor of all the deepest leaves** of a binary tree. (The same problem as 865,
smallest subtree with all the deepest nodes.)

## Background

**One post-order pass with two return values.** For every subtree compute

```text
height(subtree)   and   lca(subtree) = the LCA of the deepest leaves inside it
```

At a node, compare the heights of its two subtrees:

| Heights | Deepest leaves of this subtree | Result |
|---|---|---|
| equal | on **both** sides | the node itself |
| left taller | only in the left subtree | the left subtree's result |
| right taller | only in the right subtree | the right subtree's result |

A leaf has two empty subtrees of height 0: equal, so the leaf is its own answer. The root's result is the
answer.

**Why one pass suffices.** A two-pass solution first finds the maximum depth, then finds the LCA of the
nodes at that depth. Returning the pair `(height, candidate)` merges both: the candidate is only decided at
the level where the two sides balance.

**Returning a tuple from a tree recursion** is the standard way to combine several quantities bottom-up:
236 (LCA of two given nodes), 110 (balanced: height plus a flag), 543 (diameter: height plus best path), 968
(cameras: state plus count), 333 (largest BST subtree: min, max, size).

## Approaches

### 1. Post-order returning (height, answer of the subtree): equal heights make the node itself the answer, otherwise the deeper side's answer is passed up

**Complexity.** O(n) time, O(h) space.

<!-- code: depth_and_lca -->

## The general form

*Bottom-up tree computation returning several values per subtree:*

- 1123 / 865 LCA of the deepest leaves (height, candidate).
- 236 Lowest Common Ancestor of a Binary Tree.
- 543 Diameter of Binary Tree, 124 Binary Tree Maximum Path Sum.
- 110 Balanced Binary Tree.
- 1644 / 1650 LCA variants.

## Edge cases

- A single node.
- Exactly one deepest leaf (the leaf itself).
- Deepest leaves in both subtrees of the root (the root).
- A chain.

## Related problems

- 865, 236 Lowest Common Ancestor of a Binary Tree, 104 Maximum Depth of Binary Tree.
