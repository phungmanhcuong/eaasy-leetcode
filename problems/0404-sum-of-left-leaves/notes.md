## The task

Return the sum of all **left leaves** of a binary tree: nodes that have no children and are the left child of
their parent.

## Background

**A node cannot tell by itself whether it is a left child.** "Leaf" is a property of the node (no children);
"left" is a property of the **link from its parent**. A traversal that only looks at the current node lacks
half of the information. Two standard ways to supply it:

**1. Pass context down.** Give the recursive function an extra parameter: `isLeft`, set by the caller (`true`
when descending left, `false` when descending right, `false` for the root). At a leaf, the flag decides whether
its value counts. Passing information **from parent to child through parameters** is the top-down counterpart
of returning information from child to parent (problem 98 passes bounds, 129 passes the number built so far,
1448 passes the maximum on the path).

**2. Decide from the parent.** At each node, inspect its left child: if that child exists and is a leaf, add its
value. Then the traversal itself needs no extra state and works with any order (stack or queue).

Either way every node is visited once.

**Easy to get wrong:** the root alone is a leaf but not a *left* leaf (answer 0); a left child that has
children is not a leaf, though left leaves may be found below it; left leaves can occur inside right subtrees.

## Approaches

### 1. Depth-first search passing down whether the node is a left child

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: dfs_flag -->

### 2. Iterative traversal: from each node, look at its left child

**Complexity.** O(n) time, O(n) space for the stack in the worst case.

**Choose it when** recursion is to be avoided.

<!-- code: iterative_check_child -->

## The general form

*Tree problems where a node needs information from above:* add a parameter to the traversal.

| Problem | What is passed down |
|---|---|
| 404 Sum of Left Leaves | is this a left child? |
| 98 Validate Binary Search Tree | the allowed range of values |
| 129 Sum Root to Leaf Numbers, 257 Binary Tree Paths | the path so far |
| 1448 Count Good Nodes in Binary Tree | the maximum on the path |
| 111 / 104 depth problems | the depth |
| 993 Cousins in Binary Tree | parent and depth |

## Edge cases

- A single node (0).
- Only right children.
- A left child that is not a leaf.
- Negative values.

## Related problems

- 257 Binary Tree Paths, 129 Sum Root to Leaf Numbers, 112 Path Sum, 1448 Count Good Nodes in Binary Tree.
