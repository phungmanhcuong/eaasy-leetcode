## The task

Return the values of a binary tree in **postorder**: the left subtree, then the right subtree, then the node.

## Background

Postorder is the order in which a depth-first walk **leaves** each node for the last time. It is the order for
everything computed **bottom-up**: a node is handled when both its subtrees are finished (heights, sizes,
deleting a tree, evaluating an expression tree, the "return to the parent" recursions of problems 104, 110 and
124).

**Why the iterative version is the hardest of the three.** A node on the stack is reached **twice** from below:
after its left subtree, and after its right subtree. Only the second time may it be recorded. The stack alone
cannot tell the two visits apart. Two ways out:

**A symmetry trick.** Postorder is `left, right, node`. Its reverse is `node, right, left`: a preorder with the
children swapped. So run the easy preorder loop of problem 144, pushing the left child first (so that the right
one is handled first), and reverse the result. Short, and it produces the right list, but it is not a real
postorder *walk*: nodes are not processed in postorder, so it cannot be used when the work at each node needs
its children's results.

**A "last visited" pointer.** Peek at the top of the stack. If it has a right child that is not the node recorded
most recently, the right subtree is still to be done: go there. Otherwise both subtrees are done: record the
node, pop it, and remember it as the last one recorded. Postorder guarantees that a node's right child, when it
exists, is recorded immediately before the node, which is why comparing with a single pointer is enough.

## Approaches

### 1. Recursion

**Complexity.** O(n) time, O(h) stack.

**Choose it when** the tree is not extremely deep.

<!-- code: recursive -->

### 2. Preorder with the children swapped, then reversed

**Complexity.** O(n) time; O(n) for the list that is reversed.

**Choose it when** only the sequence of values is wanted.

<!-- code: reversed_preorder -->

### 3. One stack with a "last visited" pointer (true postorder)

**Complexity.** O(n) time, O(h) space; nodes are processed in genuine postorder.

**Choose it when** a bottom-up computation must run without recursion: at the moment a node is recorded, its
children's results are available.

<!-- code: stack_last_visited -->

## The general form

See the skeleton table in [problem 144](../0144-binary-tree-preorder-traversal/README.md). The "last visited"
loop is the iterative engine behind bottom-up tree DP for very deep trees: 104 (heights), 543 (diameter), 124
(maximum path sum), 236 (lowest common ancestor) can all be driven by it with a map from node to result.

## Edge cases

- Empty tree; one node.
- A node with only a right child (the test `top.right is not last` matters).
- Chains.

## Related problems

- 94 Binary Tree Inorder Traversal, 144 Binary Tree Preorder Traversal, 590 N-ary Tree Postorder Traversal,
  150 Evaluate Reverse Polish Notation (postorder of an expression tree).
