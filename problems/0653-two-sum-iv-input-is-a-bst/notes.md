## The task

Decide whether a binary search tree contains **two different nodes** whose values add up to `k`.

## Background

Two-sum (problems 1 and 167) with the numbers stored in a tree. Both classic two-sum methods transfer.

**Hash set (ignores the BST property).** Traverse the tree in any order, keeping the values seen so far; for
each node check whether `k − value` has been seen. O(n) time and space; works for any binary tree. Checking
*before* inserting guarantees that the two values come from different nodes (a single node with value `k/2`
must not be paired with itself).

**Sorted order + two pointers (uses the BST property).** The inorder traversal yields the values in ascending
order; then the converging two pointers of problem 167 decide in one pass.

**The O(h)-memory refinement.** The two pointers do not need the whole sorted list: a **forward** inorder
iterator (problem 173) supplies the smallest remaining value and a **reverse** inorder iterator the largest,
each with a stack of height `h`. Advance whichever side the comparison dictates, until the two iterators meet.
This is the answer to "can you do it without O(n) extra space?".

**Searching for the complement in the tree** (for each node, a BST search for `k − value`) costs O(n·h): up to
O(n²) on a degenerate tree, and it needs care not to find the node itself.

## Approaches

### 1. Traverse the tree with a set of the values seen; look up the complement

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: hash_set_dfs -->

### 2. Inorder traversal into a sorted list, then two pointers from both ends

**Complexity.** O(n) time and space (O(h) with two iterators).

**Choose it when** the BST property should be used.

<!-- code: inorder_two_pointers -->

## The general form

*Two-sum on different containers:*

| Problem | Container | Tool |
|---|---|---|
| 1 Two Sum | unsorted array | hash map |
| 167 Two Sum II | sorted array | two pointers |
| 653 Two Sum IV - Input is a BST | search tree | hash set, or inorder + two pointers / two iterators |
| 170 Two Sum III - Data structure design | stream | counts in a hash map |
| 1214 Two Sum BSTs | two trees | set of one, traversal of the other; or two iterators |

## Edge cases

- A single node.
- `k` equal to twice a node's value (not a valid pair unless the value occurs twice, which a BST here does
  not).
- Negative values.
- The two nodes in different subtrees.

## Related problems

- 1 Two Sum, 167 Two Sum II - Input Array Is Sorted, 173 Binary Search Tree Iterator, 1214.
