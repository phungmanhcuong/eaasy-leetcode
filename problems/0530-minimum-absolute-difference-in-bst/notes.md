## The task

Return the minimum absolute difference between the values of any two different nodes of a binary search tree.
(Problem 783 is identical.)

## Background

**In a sorted sequence the closest pair is adjacent.** If `a < b < c`, then `c − a` is larger than both
`b − a` and `c − b`: the minimum difference over all pairs is attained by two **neighbours** in sorted order.
So only `n − 1` pairs need checking instead of all `n(n − 1)/2`.

**A BST delivers its values sorted: inorder traversal.** Walk the tree in order, carrying the previously
visited value, and take the minimum of `current − previous`. No list, no sorting: O(n) time and O(h) stack.

**The trap: parent-child differences are not enough.** The closest two values may be far apart in the tree:
the predecessor of a node is the rightmost node of its left subtree, and for a node without a left subtree it
is an ancestor further up. In `[236, 104, 701, null, 227, null, 911]` the closest pair is 227 and 236, which
are grandchild and root. Comparing each node only with its children gives a wrong answer; the inorder
traversal compares exactly the right pairs.

**For a tree that is not a BST,** collect the values and sort them: O(n log n), same adjacent-pair scan.

## Approaches

### 1. Inorder traversal keeping the previous value: the minimum gap is between neighbours

**Complexity.** O(n) time, O(h) space.

**Choose it when** asked this question.

<!-- code: inorder_previous -->

### 2. Collect all values, sort, compare neighbours

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the tree is not known to be a search tree.

<!-- code: collect_and_sort -->

## The general form

See the "previous value in an inorder traversal" table in
[problem 501](../0501-find-mode-in-binary-search-tree/README.md). Closest-pair questions on sorted data:

- 530 / 783 Minimum Absolute Difference in BST.
- 1200 Minimum Absolute Difference (array: sort, then neighbours).
- 539 Minimum Time Difference (sorted times, plus the wrap-around pair).
- 164 Maximum Gap (the largest neighbour gap, in linear time with buckets).
- 270 Closest Binary Search Tree Value (one target: a single root-to-leaf walk).

## Edge cases

- Two nodes.
- The closest values not in a parent-child relation.
- A degenerate (list-shaped) tree.

## Related problems

- 783 Minimum Distance Between BST Nodes, 501 Find Mode in Binary Search Tree, 98 Validate Binary Search Tree,
  1200 Minimum Absolute Difference.
