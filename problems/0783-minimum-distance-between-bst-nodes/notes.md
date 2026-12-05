## The task

Return the minimum difference between the values of any two different nodes of a binary search tree.

## Background

The same question as [problem 530](../0530-minimum-absolute-difference-in-bst/README.md).

**Two facts.**

1. In a **sorted** list, the minimum difference between any two elements occurs between **neighbours**.
2. The **inorder** traversal of a BST visits the values in sorted order.

So: traverse inorder, remember the previous value, and take the minimum of `current − previous`. No list is
materialised; one variable carries the state across the traversal.

**The closest pair need not be parent and child.** Sorted neighbours can be far apart in the tree: a node and
the rightmost node of its left subtree (its inorder predecessor), for instance. Comparing only parents with
children is the classic wrong solution; the fourth test case (`89` under `69`, `90` at the root) refutes it.

**"Previous node" state.** In the recursive version it lives in a field or a closure variable (not a parameter:
it must survive returns). In the iterative version it is a local variable of the loop: one reason to know the
explicit-stack inorder traversal (94), which also yields values on demand (173).

## Approaches

### 1. Inorder traversal comparing each node with the previous one

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: inorder_recursive -->

### 2. The same with an explicit stack

**Complexity.** O(n) time, O(h) space.

**Choose it when** recursion is to be avoided.

<!-- code: inorder_iterative -->

## The general form

*Process a BST in sorted order with a "previous" variable:*

- 783 / 530 Minimum (Absolute) Difference in BST.
- 98 Validate Binary Search Tree (each value greater than the previous).
- 501 Find Mode in Binary Search Tree (runs of equal values).
- 99 Recover Binary Search Tree (find the two descents).
- 230 Kth Smallest Element in a BST (stop at the k-th).

## Edge cases

- Two nodes.
- The closest values in different subtrees (predecessor / successor far apart in the tree).
- A degenerate chain.

## Related problems

- 530 Minimum Absolute Difference in BST, 98 Validate Binary Search Tree, 94 Binary Tree Inorder Traversal.
