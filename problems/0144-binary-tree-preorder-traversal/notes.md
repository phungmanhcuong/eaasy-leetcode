## The task

Return the values of a binary tree in **preorder**: each node before its left subtree, and the left subtree
before the right.

## Background

[Problem 94](../0094-binary-tree-inorder-traversal/README.md) introduced the three depth-first orders and the
three ways to produce them (recursion, an explicit stack, Morris threading). Preorder is the order in which a
depth-first walk **first arrives** at each node, which makes it the simplest to produce iteratively.

**Why the stack version is so short.** In inorder, a node is recorded only after its left subtree, so the stack
must hold nodes that are "open". In preorder a node is finished the moment it is seen; the stack only has to
remember **subtrees still to do**. Pop a node, record it, push its right child and then its left child: the left
one is on top and is handled first. This is plain depth-first search with a stack, the form used on graphs.

**What preorder is good for.** The root comes first, so preorder is the natural **serialisation** of a tree:
reading it back, the first value is the root (problems 105, 297, 1008). It is also the order for copying a tree
and for top-down computations, where a node's result is needed by its children.

**Morris preorder** differs from Morris inorder in one line: the node is recorded on the **first** arrival
(before the thread is created and the walk goes left) instead of on the second.

## Approaches

### 1. Recursion

**Complexity.** O(n) time, O(h) stack.

**Choose it when** the tree is not extremely deep.

<!-- code: recursive -->

### 2. Loop with a stack: push right, then left

**Complexity.** O(n) time, O(h) space (the stack holds at most one pending right child per level).

**Choose it when** depth is a concern, or as the general iterative DFS template.

<!-- code: iterative_stack -->

### 3. Morris traversal (threads, no stack)

**Complexity.** O(n) time, O(1) extra space; the tree is temporarily modified.

**Choose it when** O(1) memory is required (problem 114 flattens a tree with the same idea).

<!-- code: morris -->

## The general form

*The three depth-first orders with one iterative skeleton:*

| Order | Stack version |
|---|---|
| preorder (144) | pop, record, push right, push left |
| inorder (94) | go left pushing; pop, record, go right |
| postorder (145) | a modified preorder (node, right, left) reversed; or a stack with a "last visited" pointer |

A uniform alternative: push `(node, visited)` pairs; on the first pop push the node back as visited together with
its children in the order wanted, on the second pop record it. All three orders differ then only in where the
node is re-pushed.

## Edge cases

- Empty tree.
- Chains to the left or right.

## Related problems

- 94 Binary Tree Inorder Traversal, 145 Binary Tree Postorder Traversal, 589 N-ary Tree Preorder Traversal,
  114 Flatten Binary Tree to Linked List.
