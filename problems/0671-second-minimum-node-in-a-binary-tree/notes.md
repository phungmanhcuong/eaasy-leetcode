## The task

In this special binary tree every node has zero or two children, and a node with children has the value
`min(left.val, right.val)`. Return the **second smallest distinct value** in the tree, or −1 if all values are
equal.

## Background

**What the invariant says.** Each node holds the minimum of its subtree (a tournament tree: the winner of each
match moves up). Consequences:

- the **root is the overall minimum**;
- values never decrease on the way down;
- the second minimum is the smallest value **strictly larger than the root's**.

**Pruned search.** Look for the smallest value above `root.val`:

- a node with a value **greater** than the root's is a candidate, and **nothing below it can be smaller**: do
  not descend;
- a node with a value **equal** to the root's says nothing yet: search both children and take the smaller
  result.

In a tournament tree the true minimum travels along at least one root-to-leaf path, and the answer is the best
"loser" that played against it. The search follows the copies of the minimum; when there are few of them it
visits few nodes, when all values are equal it visits everything (O(n) worst case).

**The plain way** ignores the structure: gather all values, take the second smallest distinct one. With at most
25 nodes it is entirely adequate; the pruned version shows how to use the given property.

**Sentinel.** Node values go up to 2³¹ − 1, which can itself be the answer: "nothing found" must be represented
by something outside the value range (a `long` maximum, `inf`, or a boolean), not by `Integer.MAX_VALUE`.

## Approaches

### 1. DFS that stops below any node larger than the root: such a subtree's minimum is its root

**Complexity.** O(n) in the worst case, less when few nodes equal the minimum.

**Choose it when** asked this question.

<!-- code: dfs_pruned -->

### 2. Collect the distinct values and take the second smallest

**Complexity.** O(n) time and space (plus sorting the distinct values).

**Choose it when** the tree property is not to be relied on.

<!-- code: collect_values -->

## The general form

*Use a heap-like invariant to prune a tree search:*

- 671 Second Minimum Node In a Binary Tree (min-tournament tree).
- 230 Kth Smallest Element in a BST (BST order: stop after k nodes).
- 938 Range Sum of BST, 669 (skip subtrees outside a range).
- 414 Third Maximum Number (k-th distinct extreme in an array).
- 215 Kth Largest Element (heap of size k).

## Edge cases

- All values equal (−1).
- The second minimum equals 2³¹ − 1.
- The second minimum deep in the tree under a chain of minimum-valued nodes.
- A single node.

## Related problems

- 230 Kth Smallest Element in a BST, 414 Third Maximum Number, 938 Range Sum of BST.
