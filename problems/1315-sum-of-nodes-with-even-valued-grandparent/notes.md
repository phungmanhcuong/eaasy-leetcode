## The task

Return the sum of the values of all nodes whose **grandparent** (parent's parent) has an even value.

## Background

**Carry the ancestors down.** While walking the tree, hand each child two numbers: its parent's value (the
current node) and its grandparent's value (the current node's parent). A node adds itself when the
grandparent value is even. Missing ancestors (near the root) can be given an odd stand-in value like 1.

**Alternative.** Visit every even-valued node and add the values of its grandchildren (up to four).

**Related "pass information down the tree" problems:** 1026 (max difference with an ancestor), 1448 (good
nodes), 98 (validate BST with bounds).

## Approaches

### 1. Walk the tree carrying the parent's and grandparent's values; add the node when the grandparent is even

**Complexity.** O(n) time, O(h) space.

<!-- code: carry_ancestors -->

## The general form

See [problem 1026](../1026-maximum-difference-between-node-and-ancestor/README.md): information passed down
from ancestors.

- 1315 Sum of Nodes with Even-Valued Grandparent.
- 1448 Count Good Nodes in Binary Tree.
- 1026 Maximum Difference Between Node and Ancestor.

## Edge cases

- A single node (0).
- Odd root but even nodes lower down.

## Related problems

- 1026, 1448.
