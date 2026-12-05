## The task

A tree is rooted at 0. A node is *good* if all its children's subtrees have the same size. Count the good nodes.

## Background

**Subtree sizes from the leaves up.** A node's size is 1 plus its children's sizes. While adding them up, check that every child has the
same size. Leaves have no children, so they are always good.

## Approaches

### 1. Compute every subtree's size from the leaves up; a node is good when all its children have the same subtree size (a leaf is always good)

**Complexity.** O(n).

<!-- code: equal_children -->

## The general form

*Rules about children of each node: compute subtree sizes bottom-up and check while merging.*

- 3249 Count the Number of Good Nodes.
- 2049 Count Nodes With the Highest Score.

## Edge cases

- A single path (every node has at most one child: all good).

## Related problems

- 2049.
