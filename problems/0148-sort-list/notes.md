## The task

Sort a linked list in ascending order. The follow-up asks for O(n log n) time and O(1) extra memory.

## Background

**Why merge sort is the sort for linked lists.** The three classic O(n log n) sorts ask different things of the
data:

| Sort | Needs | On a linked list |
|---|---|---|
| quicksort | swapping around a pivot; in practice random access for a good pivot | possible, awkward, O(n²) worst case |
| heapsort | random access (parent/child by index) | not available |
| **merge sort** | splitting in two and merging sequentially | splitting by slow/fast pointers, merging by re-linking: **no extra array** |

On arrays, merge sort's drawback is its O(n) buffer. On lists the merge re-links nodes (problem 21), so that
drawback disappears; and merge sort is stable.

**Top-down.** Find the middle (slow/fast pointers), cut the list there, sort each half recursively, merge. The
recurrence `T(n) = 2T(n/2) + O(n)` gives O(n log n). The recursion depth is log n, which is O(log n) extra
memory: small, but not the O(1) of the follow-up.

*The two-node trap.* The split must make progress on a list of two nodes. Starting `fast` at `head.next` makes
`slow` stop at the last node of the **first** half; with `fast = head` and a cut *after* `slow`, a two-node list
would be split into (2, 0) and recurse for ever.

**Bottom-up.** Remove the recursion by doing the merges in order of size: first merge neighbouring runs of length
1 into sorted runs of length 2, then runs of 2 into runs of 4, and so on, until one run covers the list. Each
pass is a linear sweep with a helper that cuts off a run of a given length. No stack: O(1) extra memory.

## Approaches

### 1. Merge sort, top-down: split at the middle, sort both, merge

**Complexity.** O(n log n) time; O(log n) stack.

**Choose it when** asked this question; it is a composition of two known routines.

<!-- code: merge_sort_top_down -->

### 2. Merge sort, bottom-up: merge runs of length 1, 2, 4, …

**Complexity.** log n passes of O(n): O(n log n) time; O(1) extra memory.

**Choose it when** the follow-up is asked. Keep the three pointers of each step apart: `a` and `b` (the two runs,
each cut off from the rest), `cur` (the remainder), `tail` (where the merged result is attached).

<!-- code: merge_sort_bottom_up -->

## The general form

See the table in [problem 147](../0147-insertion-sort-list/README.md). Divide-and-conquer on lists with the same
"split at the middle" step: 109 (sorted list → BST), 23 Merge k Sorted Lists (merge the lists pairwise, which is
bottom-up merge sort whose initial runs are the given lists), 143 Reorder List, 234 Palindrome Linked List.

Counting during the merge step solves inversion-type problems: 315 Count of Smaller Numbers After Self, 493
Reverse Pairs, 327 Count of Range Sum.

## Edge cases

- Empty list; one node; two nodes (the split must terminate).
- Lengths that are not a power of two (the last run of a pass is shorter or has no partner).
- Duplicates; already sorted and reversed inputs.

## Related problems

- 21 Merge Two Sorted Lists, 23 Merge k Sorted Lists, 147 Insertion Sort List, 912 Sort an Array,
  315 Count of Smaller Numbers After Self.
