## The task

Rearrange a binary search tree into a chain: the smallest node is the root, every node has **no left child**
and its right child is the next node in increasing order.

## Background

**The target order is the inorder traversal.** Visiting a BST inorder yields the nodes in increasing order;
the task is to thread them into a right-leaning list in that order.

**Relink during the traversal.** Keep a pointer `tail` to the last node already placed in the chain. When the
traversal *visits* a node (after finishing its left subtree):

```text
node.left  = null
tail.right = node
tail       = node
then traverse node.right
```

Is it safe to rewire while traversing? Yes: by the time a node is visited, its **left** subtree is complete
(so clearing `left` loses nothing), and its **right** pointer is read for the recursion immediately afterwards;
it will be overwritten only when the *next* node is attached, and that next node is the leftmost node of the
right subtree (or an ancestor), reached through the pointer just read.

**A dummy head** removes the special case of the first node: start with `tail = dummy` and return
`dummy.right` (the device from linked-list problems: 21, 203).

**The simple alternative** collects the values and builds new nodes: O(n) extra memory, nothing subtle.

**Relatives.** 114 (flatten a binary tree to a list in **pre**order), 426 (BST to a sorted circular doubly
linked list), 538 (reverse inorder with a running sum): all are "traversal with a pointer to the previously
visited node".

## Approaches

### 1. Inorder traversal that appends each node to the right of the previously visited one

**Complexity.** O(n) time, O(h) stack, reuses the nodes.

**Choose it when** asked this question.

<!-- code: inorder_relink -->

### 2. Collect the values in order, then build a new right-leaning chain

**Complexity.** O(n) time and space.

**Choose it when** the original tree must stay intact.

<!-- code: collect_then_build -->

## The general form

See [problem 783](../0783-minimum-distance-between-bst-nodes/README.md): inorder with a "previous" pointer.

- 897 Increasing Order Search Tree (relink into a right chain).
- 114 Flatten Binary Tree to Linked List (preorder).
- 426 Convert Binary Search Tree to Sorted Doubly Linked List.
- 538 Convert BST to Greater Tree (reverse inorder).
- 109 Convert Sorted List to Binary Search Tree (the opposite direction).

## Edge cases

- A single node.
- A tree that is already a right chain; a left chain.
- Left pointers must be cleared (otherwise the result contains cycles or stray subtrees).

## Related problems

- 114 Flatten Binary Tree to Linked List, 94 Binary Tree Inorder Traversal, 538, 426.
