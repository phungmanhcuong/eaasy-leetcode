## The task

Return the k-th smallest value (k starts at 1) stored in a binary search tree. The follow-up: the tree is
modified often and the query is asked often; how would you optimise?

## Background

**Inorder is sorted order.** The inorder traversal of a search tree visits the values in ascending order
(problems 94, 98). So the k-th smallest value is the k-th node visited. Nothing has to be sorted or collected:
**count visits and stop at k**.

**Why the loop version is the right one here.** The recursive traversal cannot stop in the middle without extra
plumbing (a flag or an exception). The loop with an explicit stack (problem 94, approach 2; the iterator of
problem 173) returns the moment the k-th node is popped. The cost is O(h) to reach the smallest node plus O(k)
visits: O(h + k), far less than O(n) when k is small.

**Selection by subtree sizes.** A different idea: at the root, the number of smaller values is the size of the
left subtree, `L`.

```text
k ≤ L        the answer is the k-th smallest of the left subtree
k = L + 1    the answer is the root
k > L + 1    the answer is the (k − L − 1)-th smallest of the right subtree
```

Computing `L` by counting costs O(size of the subtree), so this is slow on its own. But it becomes the best
method once **each node stores the size of its subtree**: then every step is O(1), a query is O(h), and the
sizes can be maintained along the path on every insert and delete. A search tree with subtree sizes is called an
**order-statistics tree**, and it is the answer to the follow-up. It also answers the reverse query, "what is
the rank of this value?".

## Approaches

### 1. Inorder walk with a stack, stopping at the k-th node

**Complexity.** O(h + k) time, O(h) space.

**Choose it when** asked this question.

<!-- code: inorder_stack -->

### 2. Count the nodes of the left subtree to decide which way to go

**Complexity.** As written, each level counts a whole subtree: O(n) per level, O(n·h) worst case. With stored
subtree sizes: O(h) per query.

**Choose it when** discussing the follow-up; the code shows the decision rule that an augmented tree would use.

<!-- code: count_left -->

## The general form

*Order statistics in a search tree:* inorder with early exit, or descent by subtree sizes.

- 230 Kth Smallest Element in a BST; 671 Second Minimum Node; 1038 / 538 (reverse inorder with a running sum).
- 173 BST Iterator: the same loop, paused between calls.
- 285 Inorder Successor in BST, 270 / 272 Closest BST Value(s): navigation by the BST property.
- 315 Count of Smaller Numbers After Self, 493 Reverse Pairs: rank queries on a changing set (Fenwick tree,
  order-statistics tree, or merge sort).
- 215 Kth Largest Element in an Array: selection without a tree.

## Edge cases

- k = 1 (the leftmost node) and k = n (the rightmost).
- The answer is the root.
- Degenerate trees (chains).

## Related problems

- 94 Binary Tree Inorder Traversal, 173 Binary Search Tree Iterator, 98 Validate Binary Search Tree, 215 Kth
  Largest Element in an Array.
