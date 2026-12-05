## The task

Given the preorder and the inorder traversal of a binary tree with distinct values, rebuild the tree.

## Background

**What each traversal knows** (see problem 94 for the three orders):

- **Preorder** (node, left, right) lists a subtree's **root first**. It does not say where the left subtree ends.
- **Inorder** (left, node, right) puts the root **between** its two subtrees. It does not say which value is the
  root.

Together they determine the tree: take the root from preorder, find it in inorder, and everything to its left
there is the left subtree, everything to its right the right subtree. Then the same question for each side.

```text
preorder  3 | 9 | 20 15 7        root 3
inorder   9 | 3 | 15 20 7        left subtree {9}, right subtree {15, 20, 7}
```

**Uniqueness.** One traversal alone never determines a tree. Preorder + inorder does, and so does postorder +
inorder. Preorder + postorder does **not** in general (a node with one child could have it on either side), unless
every node has zero or two children (889).

**Making it linear.** Two costs hide in the naive version:

1. Finding the root in inorder by scanning is O(n) per node: O(n²) for a chain. A **hash map value → index**,
   built once, makes it O(1). (Distinct values are what allows the map.)
2. Slicing arrays for the sub-problems copies them. Pass **index ranges** instead.

**The preorder pointer needs no arithmetic.** If the recursion builds the left subtree before the right, it
consumes the roots in exactly preorder. A single moving index over `preorder` replaces computing subtree sizes.

## Approaches

### 1. Recursion with a value-to-index map of the inorder

**Complexity.** Each node is created once with O(1) work: O(n) time; O(n) for the map plus O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive_index_map -->

### 2. One pass over both lists with a stop value

No map. Walk both lists with one pointer each. A subtree ends where inorder shows the value of the ancestor it
hangs under on the left (its *stop value*). `build(stop)`: if inorder's next value is `stop`, the subtree is
empty; otherwise take the next preorder value as root, build its left subtree with the root's own value as the
stop, step over the root in inorder, and build the right subtree with the inherited stop.

**Complexity.** O(n) time, O(h) stack, no extra table.

**Choose it when** memory matters or the values are not hashable; it is harder to derive, easy to verify once
seen.

<!-- code: one_pass_bound -->

## The general form

*Rebuild a tree from sequences: find the root, split the rest, recurse.*

| Problem | Root from | Split by |
|---|---|---|
| 105 preorder + inorder | first of preorder | position in inorder |
| 106 inorder + postorder | last of postorder | position in inorder (build right first) |
| 889 preorder + postorder | first of preorder | the left child's position in postorder |
| 1008 BST from preorder | first of preorder | value bounds (inorder is implied: sorted) |
| 108 sorted array → BST | the middle | the middle |
| 297 serialize / deserialize | preorder with null markers | the markers |
| 654 Maximum Binary Tree | the maximum | its position |

## Edge cases

- A single node.
- Chains (the recursion depth equals n).
- A node with only a left or only a right child.

## Related problems

- 106 Construct Binary Tree from Inorder and Postorder, 889, 1008, 297 Serialize and Deserialize Binary Tree.
