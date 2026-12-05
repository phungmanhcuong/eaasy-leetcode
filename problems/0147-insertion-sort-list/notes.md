## The task

Sort a singly linked list with **insertion sort** and return its head.

## Background

**Insertion sort** grows a sorted prefix one element at a time: take the next element and insert it at its place
among those already sorted. It is how most people sort a hand of cards.

| Property | Insertion sort |
|---|---|
| worst case | O(n²) comparisons (reversed input) |
| best case | O(n) (already sorted input) |
| adaptive | time O(n + number of inversions): fast on nearly sorted data |
| stable | yes, if equal elements are inserted **after** the ones already there |
| extra memory | O(1) |

Those properties are why real sort routines switch to insertion sort for short ranges (Timsort, introsort): for
small or nearly sorted inputs its low overhead beats the O(n log n) algorithms.

**Arrays versus lists.** On an array, finding the position can use binary search, but making room means shifting
elements: O(n) moves. On a linked list the insertion itself is O(1) pointer changes, but the position has to be
found by walking from the head (a singly linked list cannot be walked backwards from the sorted end, and has no
random access for binary search). Either way one of the two steps is linear, so the algorithm stays quadratic.

**The pointers.**

- `dummy` in front of the sorted part: inserting before the current head needs no special case.
- `tail`, the last sorted node. The node to insert is always `tail.next`.
- **Fast path:** if the new node is not smaller than `tail`, it is already where it belongs. This single test is
  what gives O(n) on sorted input.
- Otherwise unlink the node (`tail.next = cur.next`) and walk from `dummy` to the last node whose value is
  `≤ cur.val`. The search needs no end test: it stops at `tail` at the latest, because `tail.val > cur.val`.

## Approaches

### 1. Insertion sort with a dummy head and a fast path for the tail

**Complexity.** O(n²) time in the worst case, O(n) when the list is already sorted; O(1) extra space.

<!-- code: insertion_sort -->

## The general form

*Sorting a linked list:*

| Method | Time | Extra space | Notes |
|---|---|---|---|
| insertion sort (147) | O(n²) | O(1) | adaptive, stable |
| merge sort, top-down (148) | O(n log n) | O(log n) stack | stable; the natural list sort |
| merge sort, bottom-up (148) | O(n log n) | O(1) | merges runs of length 1, 2, 4, … |
| copy to an array and sort | O(n log n) | O(n) | simplest |

The insertion step alone ("insert a node into a sorted list") is 708 Insert into a Sorted Circular Linked List
and the building block of ordered-list data structures.

## Edge cases

- A single node; an already sorted list (fast path only).
- A new minimum (inserted right after the dummy).
- Equal values (the `<=` in the search keeps them in their original order).

## Related problems

- 148 Sort List, 21 Merge Two Sorted Lists, 708 Insert into a Sorted Circular Linked List, 75 Sort Colors.
