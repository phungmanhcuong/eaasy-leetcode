## The task

Design `serialize(root)`, which turns a binary tree into a string, and `deserialize(data)`, which rebuilds the
same tree from that string. The format is free; the codec must be stateless (deserialising may happen in
another object or process).

## Background

**What must be stored: values and shape.** One traversal of the values alone does not determine a tree
(problem 105 needed two traversals, and even then only with distinct values). The economical fix is to record
the **missing children explicitly**: a traversal that writes a marker for every null pointer determines the
tree uniquely, with any values.

**Preorder with null markers.**

```text
        1
       / \
      2   3            →    1,2,#,#,3,4,#,#,5,#,#
         / \
        4   5
```

Writing: node, left subtree, right subtree, `#` for null. Reading is the same recursion driven by the token
stream: read a token; `#` gives null; otherwise create the node, then **read its left subtree, then its right
subtree**. Each recursive call consumes exactly the tokens of one subtree, so the stream is self-delimiting and
a shared position (or an iterator) is the only state. This is why problem 331 could validate such a string by
counting slots.

**Level order with null markers** (LeetCode's own display format). Writing: BFS, enqueueing children even when
null and writing `#` for null entries. Reading: BFS again: the queue holds nodes waiting for their children,
and tokens are consumed two at a time. No recursion, so deep (list-shaped) trees are safe.

**Format details.**

- A **separator** is required: values have several digits and may be negative (`12` versus `1, 2`).
- The marker must not look like a value.
- The empty tree needs a representation (`#` in the first format, the empty string in the second).
- No state may be kept in the codec between the two calls.

**Size.** A tree with n nodes has n + 1 null pointers: about 2n + 1 tokens. More compact encodings exist: for a
*binary search tree* (problem 449) the preorder values alone suffice, since the ordering restores the shape.

## Approaches

### 1. Preorder with a marker for every null child

**Complexity.** O(n) time and space for both directions; recursion depth = tree height.

**Choose it when** asked this question: the shortest code.

<!-- code: preorder_null_markers -->

### 2. Level order (breadth-first) with null markers

**Complexity.** O(n) time and space; iterative.

**Choose it when** the tree may be very deep, or the output should match the usual level-order notation.

<!-- code: level_order -->

## The general form

*Encode a structure as a token stream that can be parsed back without ambiguity:*

| Problem | What makes the encoding self-delimiting |
|---|---|
| 297 Serialize and Deserialize Binary Tree | a marker for every null child |
| 449 Serialize and Deserialize BST | the BST order (bounds while reading preorder) |
| 428 Serialize and Deserialize N-ary Tree | the number of children after each value |
| 271 Encode and Decode Strings | a length prefix before each string |
| 331 Verify Preorder Serialization | validates format 1 by counting slots |
| 652 Find Duplicate Subtrees, 572 Subtree of Another Tree | serialisations used as hash keys |

## Edge cases

- The empty tree.
- Negative and multi-digit values.
- Trees with equal values and different shapes (values alone cannot tell them apart).
- Degenerate (list-shaped) trees: recursion depth.

## Related problems

- 449 Serialize and Deserialize BST, 331 Verify Preorder Serialization of a Binary Tree, 105, 652 Find Duplicate
  Subtrees.
