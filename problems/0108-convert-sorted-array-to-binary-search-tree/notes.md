## The task

Turn an array sorted in ascending order into a **height-balanced** binary search tree: at every node the heights
of the two subtrees differ by at most one. Any such tree is accepted.

## Background

**A sorted array *is* the inorder of the search tree.** So the task is "choose which element is the root"; the
elements before it form the left subtree and those after it the right subtree (the split of problems 95 and 105,
with no searching needed).

**Balance comes from choosing the middle.** If the root is the middle element, the two sides differ in size by at
most one. Applied recursively, sizes halve at every level, so the height is ⌈log₂(n + 1)⌉, the minimum possible.
A tree built this way is *height-balanced*: two ranges whose sizes differ by at most one produce subtrees whose
heights differ by at most one.

This is **binary search drawn as a tree**: the root is the first probe of a binary search over the array, its
children are the second probes, and so on. Searching the tree visits exactly the elements that binary search
would compare with.

**Either middle works.** For an even-sized range there are two middle elements. Taking the lower or the upper one
gives different, equally valid trees, which is why the tests accept any balanced search tree: the checker for
this problem rebuilds the returned tree, verifies the balance condition at every node, and compares its inorder
with the input.

**Slices versus indices.** Passing `nums[:mid]` and `nums[mid+1:]` copies the array at every level: O(n log n)
time and memory. Passing index bounds keeps it at O(n).

## Approaches

### 1. The middle element becomes the root, recursively

**Complexity.** Each element becomes one node: O(n) time. The recursion depth is the height, O(log n).

<!-- code: middle_as_root -->

## The general form

*Build a balanced structure by splitting a sorted range in the middle:*

- 108 sorted array → BST.
- 109 sorted **list** → BST: no random access; find the middle with slow/fast pointers (O(n log n)) or build
  during an inorder walk of the list (O(n)).
- 1382 Balance a Binary Search Tree: inorder to an array, then this problem.
- Segment trees, k-d trees, merge sort: the same halving recursion with other work at each node.

## Edge cases

- One element; two elements (one child only).
- Sizes that are not `2ᵏ − 1`: the last level is partly filled, and several shapes are valid.

## Related problems

- 109 Convert Sorted List to Binary Search Tree, 1382 Balance a Binary Search Tree, 110 Balanced Binary Tree,
  98 Validate Binary Search Tree.
