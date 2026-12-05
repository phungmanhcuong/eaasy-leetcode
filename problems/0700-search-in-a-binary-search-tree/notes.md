## The task

Find the node of a binary search tree whose value equals `val` and return the subtree rooted there, or null if
no such node exists.

## Background

**The definition of a BST is a search procedure.** Every value in a node's left subtree is smaller than the
node's value and every value in its right subtree is larger. Comparing `val` with the current node therefore
discards one whole subtree:

```text
val == node.val   → found
val <  node.val   → continue in the left subtree
val >  node.val   → continue in the right subtree
```

This is binary search (problem 704) with the tree's shape playing the role of the midpoints.

**Cost: the height, not the size.** The walk follows one root-to-leaf path: O(h). For a balanced tree
`h ≈ log₂ n`; for a degenerate tree (keys inserted in sorted order) `h = n` and the search is linear. Balanced
trees (AVL, red-black: `TreeMap` in Java) exist to keep `h` logarithmic.

**Iterative or recursive.** The recursion is a tail call: nothing happens after the recursive call returns, so
a loop expresses the same thing with O(1) memory. Prefer the loop for searching; recursion earns its place when
the structure must be rebuilt on the way back (insertion returning the new subtree: 701, deletion: 450).

This walk is the first step of every BST operation: insert (701), delete (450), floor / ceiling (270),
lowest common ancestor (235), range queries (938).

## Approaches

### 1. Walk down from the root, going left or right by comparison

**Complexity.** O(h) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative_search -->

### 2. The same as a recursion

**Complexity.** O(h) time, O(h) stack.

<!-- code: recursive_search -->

## The general form

*One comparison per level along a single path of a BST:*

- 700 Search in a Binary Search Tree.
- 701 Insert into a Binary Search Tree (search until a null link, attach there).
- 270 Closest Binary Search Tree Value (track the best seen on the path).
- 235 Lowest Common Ancestor of a BST (stop where the two keys separate).
- 285 Inorder Successor in BST (remember the last left turn).

## Edge cases

- The value is absent (null).
- The value is at the root or in a leaf.
- A degenerate (chain) tree.

## Related problems

- 701 Insert into a Binary Search Tree, 704 Binary Search, 270 Closest Binary Search Tree Value, 450.
