## The task

Decide whether a binary tree is a mirror image of itself around its centre.

## Background

**Symmetry is a relation between two trees.** "Is this tree symmetric?" cannot be answered by a recursion on one
node: the left subtree of a symmetric tree is in general not symmetric itself. The right question is about a
**pair**: *is tree `a` the mirror image of tree `b`?* and the tree is symmetric when its left subtree is the
mirror of its right subtree.

```text
mirror(null, null) = true
mirror(a, b) = a.val == b.val  and  mirror(a.left, b.right)  and  mirror(a.right, b.left)
```

This is [problem 100](../0100-same-tree/README.md) with the children paired crosswise: **outer with outer, inner
with inner**. Strengthening the question until it becomes recursive ("generalise the function") is a standard
move: the function asked for takes one tree, the function that solves it takes two.

**A wrong shortcut worth knowing.** "Every level reads the same forwards and backwards" is necessary but not
sufficient if missing children are ignored: `[1, 2, 2, null, 3, null, 3]` has palindromic level values and is not
symmetric. Positions of the gaps matter, so the comparison must include `null`s. The pair recursion handles that
through its base case.

## Approaches

### 1. Recursion on mirrored pairs

**Complexity.** Each node is visited once: O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Loop with a queue of mirrored pairs

Put pairs that must mirror each other in a queue; for each pair check the values and enqueue the two crossed
pairs of children.

**Complexity.** O(n) time, O(w) space (the widest level).

**Choose it when** the follow-up asks for an iterative solution.

> [!NOTE]
> Java's `ArrayDeque` throws on `null` elements. Missing children must be queued here, so the code uses
> `LinkedList`, which accepts them.

<!-- code: iterative -->

## The general form

See the pairing table in problem 100. Mirror-related members:

- 226 Invert Binary Tree: build the mirror (swap children everywhere).
- 951 Flip Equivalent Binary Trees: same or mirrored at each node.
- 1379-style "corresponding node" problems: walk two trees in step.
- 234 Palindrome Linked List, 125 Valid Palindrome: the one-dimensional versions (compare ends inwards).

## Edge cases

- A single node.
- Equal values on the wrong side (both children on the right, for example).
- A difference only in the inner or only in the outer pair.

## Related problems

- 100 Same Tree, 226 Invert Binary Tree, 951 Flip Equivalent Binary Trees, 572 Subtree of Another Tree.
