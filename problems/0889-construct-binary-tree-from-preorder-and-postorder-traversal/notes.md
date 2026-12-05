## The task

Given the preorder and postorder traversals of a binary tree with distinct values, reconstruct **a** tree with
those traversals (when several exist, any is accepted).

## Background

**Preorder + postorder do not determine the tree uniquely.** A node with a single child looks the same whether
the child is on the left or on the right: `pre = [1, 2]`, `post = [2, 1]` fits both. (Preorder + inorder, and
postorder + inorder, are unique: problems 105 and 106.) The convention used here: a single child is made the
**left** child.

**The shapes of the two traversals.**

```text
preorder:   root | left subtree … | right subtree …
postorder:  left subtree … | right subtree … | root
```

**Recursive split.** After the root, the next preorder value `pre[1]` is the root of the left subtree. In
postorder a subtree's root comes **last** within that subtree, so the position of `pre[1]` in postorder marks
the end of the left subtree, which gives its **size**:

```text
leftSize = postIndex[pre[1]] − postLo + 1
```

Then recurse on the two ranges. A map `value → postorder index` makes each lookup O(1): O(n) in total. Passing
index ranges (not slices) avoids copying.

**One pass with a stack.** Read the preorder values, creating nodes and keeping the current root-to-node path
on a stack. A node is **complete** when its value appears at the current postorder position: pop it and
advance. The new node is attached to the node now on top: as the left child if free, else as the right child.
O(n) time, O(h) memory, no map.

**Checking.** Because of the ambiguity, the tests verify that the returned tree's own preorder and postorder
equal the inputs, instead of comparing with one expected tree.

## Approaches

### 1. The second preorder value is the left child's root; its position in postorder gives the size of the left subtree

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: recursive_split_by_left_root -->

### 2. Read preorder creating nodes; a node is finished when its value comes up in postorder

**Complexity.** O(n) time, O(h) space.

**Choose it when** an iterative, map-free construction is wanted.

<!-- code: single_pass_with_stack -->

## The general form

*Rebuild a tree from traversals: locate the root, measure the left subtree, recurse on index ranges.*

| Problem | Given | Unique? | How the left size is found |
|---|---|---|---|
| 105 | preorder + inorder | yes | position of the root in inorder |
| 106 | inorder + postorder | yes | position of the root in inorder |
| 889 | preorder + postorder | no | position of the left root in postorder |
| 1008 | preorder of a BST | yes | values smaller than the root |
| 297 / 449 | one traversal with null markers | yes | the markers |

## Edge cases

- A single node.
- Nodes with one child (the ambiguity).
- A chain.
- Left subtree much larger than the right, and vice versa.

## Related problems

- 105 Construct Binary Tree from Preorder and Inorder Traversal, 106, 1008, 297.
