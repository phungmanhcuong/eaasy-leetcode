## The task

A tree has a letter on each node. Find the longest path in which no two neighbouring nodes have the same letter. Return
its length in nodes.

## Background

**Every path has a highest node.** At that node the path comes up from one child and goes down into another (or just
one). So for each node:

- find the longest downward chain from each child, but only children whose letter differs from the node's;
- the best path bending here is `1 + longest + second longest`;
- the chain starting at the node is `1 + longest`, which is passed up to its parent.

This is the same idea as the tree diameter ([problem 543](../0543-diameter-of-binary-tree/README.md)), with a rule on
which edges may be used.

**Deep trees.** The tree can be a chain of 10⁵ nodes, so process children before parents without recursion.

## Approaches

### 1. For each node, find the longest downward chain from each child whose letter differs; the best path through the node joins its two longest such chains; process children before parents (no recursion)

**Complexity.** O(n).

<!-- code: two_best_chains -->

## The general form

See [problem 543](../0543-diameter-of-binary-tree/README.md): longest path in a tree = at each node, join its two longest
child chains.

- 2246 Longest Path With Different Adjacent Characters.
- 543 Diameter of Binary Tree.
- 1245 Tree Diameter.

## Edge cases

- One node.
- All letters the same (1).

## Related problems

- 543, 1245.
