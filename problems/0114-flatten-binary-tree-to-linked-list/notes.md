## The task

Rearrange a binary tree in place into a "linked list": every node's left pointer is null and its right pointer
leads to the next node in **preorder**. The follow-up asks for O(1) extra memory.

## Background

The target order is preorder (node, left, right). The difficulty is that linking a node to its preorder
successor overwrites its `right` pointer, which is still needed to find the right subtree. Three ways to avoid
losing it, each a technique of its own:

**1. Move the right subtree before overwriting (in place, O(1)).** At a node with a left child: the preorder of
the subtree is `node, [left subtree], [right subtree]`. The last node of the left subtree in preorder is its
**rightmost** node. Attach the right subtree there, then move the left subtree to the right side. Nothing is
lost, and the same step is applied at the next node down the right pointer. This is the threading idea of the
Morris traversal (problem 94), used to restructure instead of to visit.

**2. Process the nodes in reverse order.** If nodes are handled in **reverse preorder** (right, left, node), then
when a node is reached, both its subtrees have already been processed and linked, so overwriting its pointers
loses nothing. One global `next` holds the node that should follow. Building a linked structure from the back so
that "the rest" is always ready is the same trick as building a list by prepending.

**3. Let a stack remember what would be lost.** The standard stack-based preorder pushes the right child before
the left one; the pending right subtrees sit on the stack while the pointers are rewritten.

## Approaches

### 1. Rewire in place: hang the right subtree under the left subtree's last node

**Complexity.** Each node is passed once by `node`, and each edge at most once by the inner search for the
rightmost node: O(n) time, O(1) extra space.

**Choose it when** the follow-up (O(1) memory) is asked.

<!-- code: morris_like -->

### 2. Recursion in reverse preorder with a "next" pointer

**Complexity.** O(n) time, O(h) stack.

**Choose it when** you want the shortest code and a short argument for correctness.

<!-- code: reverse_preorder -->

### 3. Preorder with a stack, linking as it goes

**Complexity.** O(n) time, O(h) space.

**Choose it when** you already have the iterative preorder in mind; it is that loop plus two assignments.

<!-- code: stack_preorder -->

## The general form

*Re-link the nodes of a tree into a sequence, in place:*

- 114 Flatten Binary Tree to Linked List: preorder, via `right`.
- 897 Increasing Order Search Tree: inorder, via `right`.
- 426 Convert BST to Sorted Doubly Linked List: inorder, both pointers, circular.
- 430 Flatten a Multilevel Doubly Linked List: the same "splice the child list in before the rest" step.
- 116 / 117 Populating Next Right Pointers: link each level sideways, using the links already made as the queue.

## Edge cases

- Empty tree; one node.
- A node with only a left child (its right pointer was null).
- A left subtree whose last preorder node is deep on a right chain.
- Left pointers must all be null afterwards.

## Related problems

- 144 Binary Tree Preorder Traversal, 94 (Morris traversal), 897 Increasing Order Search Tree,
  430 Flatten a Multilevel Doubly Linked List.
