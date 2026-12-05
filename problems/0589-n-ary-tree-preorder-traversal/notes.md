## The task

Return the preorder traversal of an N-ary tree: each node before its children, children from left to right.
The follow-up asks for an iterative solution.

## Background

Problem 144 (binary preorder) with a list of children.

**Recursive.** Visit the node, then recurse into every child in order.

**Iterative with a stack.** Pop a node, output it, push its children. A stack returns what was pushed **last**
first, so the children must be pushed **in reverse order** for the leftmost child to be processed next. This is
the same reason the binary version pushes right before left.

The explicit stack holds the nodes whose subtrees are still to be visited: exactly what the call stack of the
recursive version holds implicitly (the remaining children of each ancestor). Preorder is the easiest traversal
to make iterative because a node is finished the moment it is popped; nothing has to be remembered about it.

**Compare with postorder (problem 590):** a node must be output *after* its children, so either the result is
built in "node, children right-to-left" order and reversed at the end, or a visited marker is kept.

## Approaches

### 1. Recursion: the node, then each child in order

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Explicit stack: push the children in reverse order

**Complexity.** O(n) time, O(n) stack in the worst case (a very wide node).

**Choose it when** the follow-up asks for iteration.

<!-- code: iterative_stack -->

## The general form

See [problem 429](../0429-n-ary-tree-level-order-traversal/README.md) (N-ary traversal family) and the
iterative traversals of problems 94, 144 and 145.

## Edge cases

- The empty tree.
- A single node.
- The order of the children (left to right must be preserved by the stack).

## Related problems

- 144 Binary Tree Preorder Traversal, 590 N-ary Tree Postorder Traversal, 429, 341 Flatten Nested List Iterator.
