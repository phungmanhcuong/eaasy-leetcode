## The task

Return the sum of the values of all nodes of a binary search tree that lie in `[low, high]`.

## Background

**Use the BST property to skip subtrees.** At a node with value `v`:

- everything in the **left** subtree is smaller than `v`: worth visiting only if `v > low`;
- everything in the **right** subtree is larger than `v`: worth visiting only if `v < high`.

```text
if low ≤ v ≤ high: add v
if v > low:  go left
if v < high: go right
```

**Cost.** The visited nodes are those in range plus the two boundary paths: O(h + k) for `k` nodes in range
in a balanced tree. The worst case stays O(n) (everything in range, or a degenerate tree).

**The same three-way decision** is the core of every range operation on a search tree: 669 (trim a BST to a
range), 700 / 701 (search, insert), range queries in segment trees ("no overlap / total overlap / partial
overlap").

**Iteration.** An explicit stack avoids deep recursion on skewed trees (up to 2 · 10⁴ nodes).

**The unpruned traversal** ignores the ordering: correct for any binary tree and the baseline to compare
against.

## Approaches

### 1. Traverse with pruning: go left only if the value is above low, right only if it is below high

**Complexity.** O(n) worst case, far fewer nodes when the range is narrow; O(h) stack.

**Choose it when** asked this question.

<!-- code: pruned_traversal -->

### 2. Visit every node and add the values inside the range

**Complexity.** O(n) always.

<!-- code: visit_everything -->

## The general form

*Range operations on a BST: prune by comparing the node with the range.*

- 938 Range Sum of BST (aggregate).
- 669 Trim a Binary Search Tree (restructure).
- 230 Kth Smallest Element in a BST, 285 Inorder Successor.
- 272 Closest Binary Search Tree Value II.
- 307 Range Sum Query - Mutable (the segment-tree analogue).

## Edge cases

- No node in range (0).
- The whole tree in range.
- Bounds that are not values of the tree.
- A degenerate (chain) tree.

## Related problems

- 669 Trim a Binary Search Tree, 700 Search in a Binary Search Tree, 230.
