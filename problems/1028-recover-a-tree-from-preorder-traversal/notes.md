## The task

A preorder traversal of a binary tree was printed as: for each node, `D` dashes (`D` = its depth) followed
by its value. A node with one child has it as the **left** child. Rebuild the tree.

## Background

**Preorder plus depth is enough.** Reading the tokens `(depth, value)` in order, the parent of a node at
depth `d` is the **most recent node at depth `d − 1`**: in preorder, everything between a node and its
descendants belongs to its subtree.

**Keep the current path on a stack.** The stack holds the root-to-node path of the last node read, so the
element at index `k` has depth `k`. For a new token at depth `d`:

```text
cut the stack down to size d            (the top is now the parent, at depth d − 1)
attach the node: left if the parent has no left child, else right
push the node
```

Each node is pushed and popped once: O(n).

**Parsing details.** Count consecutive dashes for the depth; read a multi-digit number for the value.

**Left before right** follows from preorder (the left subtree is listed first) and from the rule for single
children.

**The same stack-of-ancestors technique** rebuilds trees from other nested formats: 1008 (BST from
preorder, depth implied by values), 536 / 606 (tree and string with parentheses), 331 (verify a preorder
serialisation), 297, 388 (longest absolute file path: depth by tabs), 71 (simplify path).

## Approaches

### 1. Read (depth, value) tokens; keep the current root-to-node path on a stack and cut it back to the token's depth

**Complexity.** O(n) time, O(h) space.

<!-- code: stack_by_depth -->

## The general form

*Rebuild a hierarchy from a flat listing with depth markers: a stack holding the current path.*

- 1028 Recover a Tree From Preorder Traversal (dashes).
- 388 Longest Absolute File Path (tabs).
- 536 Construct Binary Tree from String (parentheses).
- 1008 Construct Binary Search Tree from Preorder Traversal.
- 297 Serialize and Deserialize Binary Tree.

## Edge cases

- A single node.
- Multi-digit values.
- A node with one child (left).
- Returning from a deep left branch to attach a right child near the root.

## Related problems

- 1008, 388 Longest Absolute File Path, 297.
