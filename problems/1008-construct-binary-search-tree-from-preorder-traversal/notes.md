## The task

Build the binary search tree whose **preorder traversal** is the given array of distinct values.

## Background

**A BST's preorder determines it.** Preorder = root, then all smaller values (left subtree), then all larger
values (right subtree). The straightforward construction splits the rest of the array at the first value
larger than the root and recurses: O(n²) in the worst case (or O(n log n) with binary search).

**O(n) with an upper bound and one index.** Read the array once with a shared index. Each recursive call
builds a subtree whose values must be **below a bound**:

```text
build(bound):
    if next value > bound: return null         (it belongs higher up)
    node = next value;  advance
    node.left  = build(node.val)
    node.right = build(bound)
```

A lower bound is unnecessary: a valid preorder guarantees that the next value fits somewhere, and the
recursion structure already ensures it is larger than the nodes it must be to the right of.

**Iterative: a decreasing stack of ancestors.** Keep the path of nodes still waiting for a right child. A new
value smaller than the top becomes its left child. Otherwise pop while the stack top is smaller than the
value: the **last popped** node is the parent (the deepest ancestor smaller than the value), and the new node
is its right child. Push the new node.

**The same stack validates** a preorder sequence (255) and is the monotonic stack behind Cartesian trees (654
/ 998).

**Equivalent slower methods**: insert the values one by one into a BST (O(n · h)); or sort to get the inorder
and use 105.

## Approaches

### 1. Consume the preorder with one index; a subtree takes values while they stay below its upper bound

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursion_with_bound -->

### 2. Stack of the current right spine: a larger value pops to its parent and becomes a right child, a smaller one becomes a left child

**Complexity.** O(n) time, O(h) space.

**Choose it when** an iterative construction is requested.

<!-- code: stack_of_ancestors -->

## The general form

*Rebuild a tree from one traversal plus an ordering property:*

- 1008 Construct Binary Search Tree from Preorder Traversal.
- 255 Verify Preorder Sequence in Binary Search Tree.
- 105 / 106 Construct Binary Tree from two traversals.
- 449 Serialize and Deserialize BST (preorder is enough for a BST).
- 654 Maximum Binary Tree, 998 Maximum Binary Tree II.

## Edge cases

- A single value.
- Decreasing input (left chain) and increasing input (right chain).
- A value that becomes the right child of a node several levels up the current path.

## Related problems

- 255, 105, 449, 701 Insert into a Binary Search Tree.
