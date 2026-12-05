## The task

Design `serialize` and `deserialize` for a **binary search tree**, with the encoded string **as compact as
possible**.

## Background

Problem 297 serialises an arbitrary binary tree and has to write a marker for every null child, because values
alone do not determine the shape. **A search tree needs no markers:** the ordering of its keys restores the
shape.

**Preorder determines a BST.** The first value is the root; all following values smaller than it form the left
subtree (in preorder), the larger ones the right subtree, recursively. (Equivalently: sorting the values gives
the inorder, and preorder + inorder determine a tree, problem 105.) So the encoding is just the preorder list of
values: `n` numbers instead of `2n + 1` tokens.

**Rebuilding in O(n): bounds instead of searching.** Splitting the list at "the first value larger than the
root" for every subtree costs O(n²) on a degenerate tree. The efficient reader keeps a position in the list and
passes an **allowed interval** `(low, high)` down the recursion, the same bounds that validate a BST in problem
98:

```text
build(low, high):
    if the next value is not inside (low, high):   return null         (it belongs to an ancestor's right side)
    take it as the node
    node.left  = build(low, node.val)
    node.right = build(node.val, high)
```

Each value is consumed exactly once; a failed bounds test costs O(1) and returns without consuming. Total O(n).
This is problem 1008 (Construct BST from Preorder Traversal).

**The simple reader:** insert the values one by one in preorder order into an empty BST. Because a parent
always precedes its descendants in preorder, the insertions recreate the original tree exactly. It costs
O(n·h), O(n²) for a chain.

**Even more compact:** write each value as fixed-width binary (4 bytes) with no separators. The idea that
structure can be recovered from an invariant instead of being stored is the point; the exact byte format is
secondary.

## Approaches

### 1. Preorder values only; rebuild by passing value bounds down the recursion

**Complexity.** O(n) for both directions.

**Choose it when** asked this question.

<!-- code: preorder_with_bounds -->

### 2. Preorder values only; rebuild by inserting them one by one

**Complexity.** O(n·h): O(n log n) for a balanced tree, O(n²) for a chain (marked slow).

**Choose it when** a short reader is wanted and the trees are small or balanced.

<!-- code: preorder_insert -->

## The general form

See the table in [problem 297](../0297-serialize-and-deserialize-binary-tree/README.md): what makes an encoding
self-delimiting. For search trees the invariant does the work:

- 449 Serialize and Deserialize BST, 1008 Construct Binary Search Tree from Preorder Traversal.
- 98 Validate Binary Search Tree (the same bounds, used for checking).
- 255 Verify Preorder Sequence in BST (a stack and a lower bound).
- 108 Convert Sorted Array to BST (the inorder alone, if any balanced shape will do).

## Edge cases

- The empty tree (the empty string).
- A single node.
- Degenerate chains in both directions (the recursion depth equals n).
- Keys 0 and 10⁴.

## Related problems

- 297 Serialize and Deserialize Binary Tree, 1008, 98 Validate Binary Search Tree, 105.
