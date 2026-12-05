## The task

Return the postorder traversal of an N-ary tree: every node **after** all of its children, children from left
to right. The follow-up asks for an iterative solution.

## Background

Problem 145 (binary postorder) with a list of children.

**Recursive.** Recurse into every child in order, then output the node.

**Why iterative postorder is harder than preorder.** When a node is taken from the stack for the first time, it
cannot be output yet: its children come first. Something must distinguish "arriving at the node" from
"returning to it after the children".

**The reversal trick.** Consider the order *"node, then children from right to left"*. That is a preorder
traversal with the children order mirrored, and it is easy to produce with a stack (push the children left to
right, so the rightmost is popped first). **Reversing** that sequence gives *"children from left to right, then
the node"*: exactly postorder.

```text
modified preorder:   1  4  2  3  6  5         (node, children right to left)
reversed:            5  6  3  2  4  1         (postorder)
```

Build the output from the back (insert at the front of a linked list) or reverse once at the end.

**When the trick is not acceptable.** It produces the right list but does not *process* nodes in postorder
(the root is handled first). If the work at each node needs its children's results (computing sizes, freeing
nodes), use the faithful iterative postorder instead: a stack of (node, visited flag) or (node, index of the
next child to visit).

## Approaches

### 1. Recursion: each child in order, then the node

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Stack producing node, children right-to-left; reverse at the end

**Complexity.** O(n) time and space.

**Choose it when** the follow-up asks for iteration and only the order of the output matters.

<!-- code: iterative_reversed_preorder -->

## The general form

See [problem 429](../0429-n-ary-tree-level-order-traversal/README.md) (N-ary traversal family) and problem 145
(binary postorder: the same reversal trick, or a visited marker).

## Edge cases

- The empty tree.
- A single node.
- The order of the children in the output (left to right).

## Related problems

- 145 Binary Tree Postorder Traversal, 589 N-ary Tree Preorder Traversal, 429, 559.
