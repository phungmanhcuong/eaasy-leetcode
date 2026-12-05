## The task

Convert a binary search tree into a *greater tree*: every key becomes the original key plus the sum of all keys
**greater than** it. (Problem 1038 is identical.)

## Background

**On a sorted array this is a suffix sum.** If the keys were listed in increasing order, each element would be
replaced by the sum of itself and everything to its right: scan from the right with a running total.

**A BST read from the right.** The inorder traversal (left, node, right) visits keys in increasing order;
swapping the two recursive calls gives the **reverse inorder** (right, node, left), which visits them in
**decreasing** order. Carry a running sum through that traversal: when a node is visited, the sum holds exactly
the keys greater than it, so add the node's key and write the total back.

The running sum is state that lives **across** the recursion (a field, a `nonlocal` variable, or a mutable
holder), not a parameter passed down or a value returned from a subtree: it follows the *order of visiting*,
not the shape of the tree. The same device carried the "previous value" in problems 98, 501 and 530.

**Iterative form.** The explicit-stack inorder traversal of problem 94 with left and right exchanged: push the
whole right spine, pop, process, continue in the left child.

One traversal, O(n); nothing is recomputed per node, although each node's new value depends on up to all the
others.

## Approaches

### 1. Reverse inorder (right, node, left) with a running sum

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: reverse_inorder -->

### 2. The same traversal with an explicit stack

**Complexity.** O(n) time, O(h) space, no recursion.

**Choose it when** the tree may be deep.

<!-- code: iterative_stack -->

## The general form

See the inorder table in [problem 501](../0501-find-mode-in-binary-search-tree/README.md). *Sorted-order
processing of a BST with running state:*

- 538 / 1038 Convert BST to Greater Tree (reverse inorder, running sum).
- 230 Kth Smallest Element in a BST (inorder, counter); the k-th largest uses reverse inorder.
- 938 Range Sum of BST (inorder restricted to a range).
- 897 Increasing Order Search Tree (inorder, relinking).
- 99 Recover Binary Search Tree (inorder, find the two out-of-place nodes).

## Edge cases

- The empty tree.
- A single node (unchanged).
- Negative keys.
- Degenerate chains in either direction.

## Related problems

- 1038 Binary Search Tree to Greater Sum Tree, 94 Binary Tree Inorder Traversal, 230, 938 Range Sum of BST.
