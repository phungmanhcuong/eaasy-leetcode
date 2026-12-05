## The task

Every node (except the root) at the same time moves to a new parent: its closest ancestor with the same letter, if there is one. Return every
subtree size in the new tree.

## Background

**Closest ancestor by letter.** During a DFS, keep a stack per letter of the ancestors on the current path. The top of a letter's stack is the
closest ancestor with that letter. Push a node when we enter it, pop it when we leave.

**Subtree sizes.** A new parent is always an ancestor in the old tree. So the old preorder still lists every parent before its children.
Walking it backwards adds each size to the new parent.

## Approaches

### 1. Walk the tree with a DFS, keeping for every letter the closest ancestor with that letter; that ancestor becomes the new parent; then add subtree sizes from the leaves up (the original preorder still lists parents before children)

**Complexity.** O(n).

<!-- code: letter_stacks -->

## The general form

*"Closest ancestor with a property": a DFS with a stack per property value.*

- 3331 Find Subtree Sizes After Changes.
- 1857 Largest Color Value in a Directed Graph.

## Edge cases

- No node moves.

## Related problems

- 1857.
