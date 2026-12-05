## The task

Remove from a binary search tree every node whose value lies outside `[low, high]`, keeping the relative
structure of the remaining nodes (a kept descendant stays a descendant). Return the new root.

## Background

**The BST order tells which whole subtrees go.** If a node's value is below `low`, the node **and its entire
left subtree** are below `low`: only its right subtree can contain survivors. Symmetrically for a value above
`high`.

**Recursion that returns the new subtree root.** `trim(node)` returns the root of the trimmed version of the
subtree:

```text
node is null        → null
node.val < low      → trim(node.right)          the node is replaced by what survives on its right
node.val > high     → trim(node.left)
otherwise           → node, with node.left = trim(node.left) and node.right = trim(node.right)
```

*Returning the replacement to the parent* is the standard way to modify a tree's structure without parent
pointers (deletion in 450, insertion in 701, pruning in 814, flattening). The caller writes
`node.left = trim(node.left)` and need not know whether anything changed.

**The iterative version** uses the same facts in three steps: walk down to the first node inside the range (the
new root); then walk down the **left border** removing left children that are too small (replacing each by its
right subtree, repeatedly); then the mirror image on the right border. Only the two borders ever need repair:
everything strictly between them is inside the range. O(1) extra memory.

**Pruning.** Only nodes along the two boundary paths are examined for removal; the recursion still visits the
kept nodes, O(n) in the worst case.

## Approaches

### 1. Recursion that returns the trimmed subtree: a node outside the range is replaced by one of its trimmed sides

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive_trim -->

### 2. Move the root into the range, then repair the left and right borders with loops

**Complexity.** O(n) time, O(1) space.

**Choose it when** recursion depth is a concern.

<!-- code: iterative_trim -->

## The general form

*Tree surgery by "return the new root of this subtree":*

- 669 Trim a Binary Search Tree (drop by range).
- 450 Delete Node in a BST, 701 Insert into a Binary Search Tree.
- 814 Binary Tree Pruning, 1325 Delete Leaves With a Given Value (drop by a postorder condition).
- 1110 Delete Nodes And Return Forest.
- 938 Range Sum of BST (the same range pruning, reading instead of cutting).

## Edge cases

- The root itself is outside the range (the answer's root is deeper).
- A kept node below a removed one (it moves up).
- Nothing to remove.
- Everything on one side removed.

## Related problems

- 450 Delete Node in a BST, 938 Range Sum of BST, 814 Binary Tree Pruning, 701.
