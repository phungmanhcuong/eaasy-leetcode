## The task

Turn a singly linked list sorted in ascending order into a height-balanced binary search tree. Any such tree is
accepted.

## Background

[Problem 108](../0108-convert-sorted-array-to-binary-search-tree/README.md) solved this for an array: the middle
element is the root, recurse on both halves. A linked list has **no random access**, so "the middle element" is
no longer free. Three answers, in increasing order of insight:

**1. Make it an array.** Copy the values, then solve problem 108. O(n) time, O(n) extra memory. Entirely
reasonable in practice.

**2. Find the middle by walking.** The slow/fast pointer technique finds the middle of a list range in one walk:
`fast` advances two nodes for each node of `slow`; when `fast` reaches the end, `slow` is in the middle. Each
level of the recursion walks all its ranges once, and there are log n levels: O(n log n) time, no extra memory
besides the recursion.

**3. Do not look for the middle at all.** The sorted list is the tree's **inorder** sequence. An inorder
construction creates nodes in exactly list order: *build the left subtree, then the root, then the right
subtree*. So fix the **shape** first (a subtree of `size` nodes has `size / 2` nodes on the left) and fill in
the values by consuming the list front to back while the recursion unwinds:

```text
build(size):
    left = build(size / 2)          # consumes the first size/2 list nodes
    root = next list node           # the list pointer is now exactly at this subtree's root
    right = build(size - size/2 - 1)
```

"Decide the structure from the sizes, then fill it by simulating the traversal that matches the data order" is a
strong technique whenever data arrives as a stream in a known traversal order.

## Approaches

### 1. Build in inorder while walking the list once

**Complexity.** One counting pass plus one node per list element: O(n) time; O(log n) stack.

**Choose it when** the best bound is wanted without copying the list.

<!-- code: inorder_build -->

### 2. Find the middle with slow and fast pointers, recurse on both halves

A range is described by its first node and the node just after its last (`end`, exclusive), so the list never
has to be cut.

**Complexity.** T(n) = 2T(n/2) + O(n) = O(n log n) time; O(log n) stack.

**Choose it when** asked this question in an interview setting: it reuses two standard tools (middle of a list,
middle as root) and is easy to argue.

<!-- code: slow_fast_middle -->

### 3. Copy to an array, then problem 108

**Complexity.** O(n) time, O(n) space.

**Choose it when** simplicity wins, which is most of the time outside interviews.

<!-- code: to_array -->

## The general form

*Build a tree from data that can only be read in sequence:* fix the shape by sizes, fill by simulating the
matching traversal.

- 109 sorted list → BST (inorder).
- 1008 BST from preorder, 105 / 106 with the "stop value" variants: consume a traversal with one moving pointer.
- 297 / 449 deserialisation: consume a preorder token stream.
- 426 BST → sorted doubly linked list: the opposite direction, also an inorder walk.

Slow/fast pointers on their own: 876 Middle of the Linked List, 141 / 142 cycle detection, 234 Palindrome Linked
List, 148 Sort List.

## Edge cases

- Empty list; one node; two nodes.
- Lengths that are not `2ᵏ − 1` (several valid shapes).

## Related problems

- 108 Convert Sorted Array to BST, 876 Middle of the Linked List, 148 Sort List, 1382 Balance a BST.
