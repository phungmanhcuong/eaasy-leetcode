## The task

Given the inorder and the postorder traversal of a binary tree with distinct values, rebuild the tree.

## Background

This is [problem 105](../0105-construct-binary-tree-from-preorder-and-inorder-traversal/README.md) seen in a
mirror. Read its background first; only the differences are listed here.

**Postorder (left, right, node) lists the root last.** Reading postorder **backwards** gives
`node, right, left`: a preorder in which the right subtree comes before the left. So:

- take roots from the **end** of postorder, moving left;
- split the inorder range at the root, as before;
- build the **right** subtree first, then the left, because that is the order in which the backward reading
  hands out the roots.

```text
postorder  9 | 15 7 20 | 3        root 3 (last)
inorder    9 | 3 | 15 20 7        left {9}, right {15, 20, 7}
```

Swapping the two recursive calls is the classic mistake: the code still runs, but takes the roots of the right
subtree for the left one.

**A useful symmetry to remember.** Every statement about (preorder, left, forward) has a twin about (postorder,
right, backward). Many tree algorithms come in such pairs; deriving one from the other is safer than writing the
second from scratch.

## Approaches

### 1. Recursion with a value-to-index map, roots taken from the back

**Complexity.** O(n) time, O(n) space for the map, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive_index_map -->

### 2. One pass from the back with a stop value

The mirrored version of problem 105's second approach: both lists are read right to left, the right subtree of a
node ends where inorder shows the node itself.

**Complexity.** O(n) time, O(h) stack, no map.

<!-- code: one_pass_bound -->

## The general form

See the table in problem 105.

## Edge cases

- A single node; chains to either side.
- The order of the two recursive calls (right before left).

## Related problems

- 105 Construct Binary Tree from Preorder and Inorder Traversal, 889 Construct Binary Tree from Preorder and
  Postorder Traversal, 145 Binary Tree Postorder Traversal.
