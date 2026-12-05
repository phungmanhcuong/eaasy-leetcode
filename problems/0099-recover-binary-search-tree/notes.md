## The task

Exactly two nodes of a binary search tree have had their values swapped by mistake. Restore the tree without
changing its structure. The follow-up asks for O(1) extra memory.

## Background

**Reduce the tree to a sequence.** The inorder traversal of a search tree is sorted (problems 94, 98). Swapping
two values of the tree swaps two elements of that sorted sequence. So the question becomes: *in an almost-sorted
array where two elements were swapped, find them.*

**Where does the order break?** Call a position a *drop* when an element is larger than its successor.

```text
sorted:          1 2 3 4 5 6 7
swap 2 and 6:    1 6 3 4 5 2 7        two drops: 6>3 and 5>2     → first = 6 (left of drop 1), second = 2 (right of drop 2)
swap 3 and 4:    1 2 4 3 5 6 7        one drop:  4>3             → first = 4, second = 3 (both from the same drop)
```

Swapping elements that are far apart creates **two** drops; swapping neighbours creates **one**. One rule covers
both: the misplaced larger value is the **left element of the first drop**, the misplaced smaller value is the
**right element of the last drop**. In code: set `first` once, overwrite `second` at every drop.

**Do it during the walk.** No array is needed: an inorder traversal with a `prev` pointer (the technique of
problem 98's second approach) sees every neighbouring pair of the sequence. Finally swap the two **values**; the
structure of the tree is never touched.

**Constant memory.** Any stack or recursion costs O(h). The Morris traversal (problem 94) threads the tree to
find its way back and uses O(1) extra memory; the same pair test is placed at its "visit" point. The walk must
run to the end even after both nodes are found, because it has threads to remove.

## Approaches

### 1. Inorder walk: find the one or two places where the order drops

**Complexity.** O(n) time, O(h) space for the stack.

**Choose it when** asked this question.

<!-- code: inorder_two_drops -->

### 2. The same with Morris traversal

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** the follow-up is asked.

<!-- code: morris -->

## The general form

*Questions about a search tree = questions about a sorted sequence, answered during an inorder walk with a
"previous" pointer.* (See the list in problem 98.) The array version of this problem, "find the two swapped
elements of an almost sorted array", and its relatives:

- 581 Shortest Unsorted Continuous Subarray: the leftmost and rightmost positions that are out of order.
- 969 / 1053-style "fix with one swap" problems.
- 426 Convert BST to Sorted Doubly Linked List, 897 Increasing Order Search Tree: restructure during the same
  walk.

## Edge cases

- The two swapped values are neighbours in sorted order (a single drop).
- Parent and child swapped; root swapped with a leaf.
- A tree of two nodes.
- The smallest and largest values swapped.

## Related problems

- 98 Validate Binary Search Tree, 94 Binary Tree Inorder Traversal, 230 Kth Smallest Element in a BST,
  581 Shortest Unsorted Continuous Subarray.
