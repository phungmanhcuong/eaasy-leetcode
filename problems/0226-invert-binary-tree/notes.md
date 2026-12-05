## The task

Invert a binary tree: produce its mirror image, in which the left and right children of every node are swapped.

## Background

The smallest complete example of **structural recursion on a tree**:

```text
mirror(empty) = empty
mirror(node)  = node with  left = mirror(old right),  right = mirror(old left)
```

Two points to take from it.

**Every node is treated the same way, and the order does not matter.** Swapping the children before recursing
(preorder), after (postorder), or level by level all produce the mirror, because the operation at one node does
not depend on what was done at any other. So *any* traversal that visits every node once can drive it: recursion,
a queue, a stack. Recognising when a per-node operation is order-independent tells you that the choice of
traversal is free.

**The one pitfall: overwriting a pointer before using it.** Written as two statements,

```text
root.left  = mirror(root.right)
root.right = mirror(root.left)      ← root.left has already been replaced
```

the second line mirrors the wrong subtree (it mirrors the result of the first line again). Save one side in a
variable, or assign both at once as Python's tuple assignment does (its right-hand side is fully evaluated
before anything is stored).

Mirroring is its own inverse: applying it twice restores the tree. A tree is symmetric (problem 101) exactly
when it equals its mirror.

## Approaches

### 1. Recursion: swap the children, invert both subtrees

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Loop with a queue: swap the children of every node

**Complexity.** O(n) time, O(w) space.

**Choose it when** the tree may be very deep.

<!-- code: iterative -->

## The general form

*Transform a tree by doing the same local operation at every node:*

- 226 Invert Binary Tree (swap children).
- 617 Merge Two Binary Trees, 100 Same Tree, 101 Symmetric Tree: paired traversals (see problem 100).
- 114 Flatten Binary Tree, 897 Increasing Order Search Tree: re-link, where the order of work **does** matter.
- 951 Flip Equivalent Binary Trees: are two trees equal up to swaps at some nodes?
- 2415 Reverse Odd Levels of Binary Tree: mirror only the values of selected levels.

## Edge cases

- Empty tree; a single node.
- A node with one child (the child changes side).
- A chain.

## Related problems

- 101 Symmetric Tree, 100 Same Tree, 951 Flip Equivalent Binary Trees, 617 Merge Two Binary Trees.
