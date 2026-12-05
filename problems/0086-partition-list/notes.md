## The task

Rearrange a linked list so that all nodes with a value less than `x` come before all nodes with a value greater
than or equal to `x`, **keeping the original order inside each of the two groups**.

## Background

**Stable partition.** Partitioning splits data by a yes/no test. It is *stable* when each group keeps its
internal order. On an array, the fast in-place partitions (problem 27's swap-with-last, 75's three regions,
quicksort's partition) are **not** stable, and a stable in-place array partition in O(n) time needs elaborate
machinery. On a linked list stability is free: nodes can be appended to the end of a group without moving
anything else.

**Build separate lists, then join.** Walk the list once and append each node to one of two growing lists, each
with its own dummy head and tail pointer. At the end link the tail of the first to the head of the second. This
"distribute into chains, then concatenate" idea handles any number of groups (328 Odd Even Linked List has two,
bucket-based sorts have many).

**The one trap: a cycle.** Nodes are reused, so the last node of the second list still carries its old `next`
pointer, which may point to a node that is now earlier in the result. Without `large.next = null` the output is
an endless loop.

## Approaches

### 1. Build two lists and join them

**Complexity.** One pass: O(n) time; four extra pointers: O(1) space.

**Choose it when** asked this question.

<!-- code: two_lists -->

### 2. Move small nodes forward behind a boundary

Keep `boundary`, the last node of the small part. Scan the rest; whenever a small node is found, unlink it and
insert it directly after `boundary`. Leading small nodes are skipped first, so that a node is never "moved" to
where it already is (which would create a self-link).

**Complexity.** O(n) time, O(1) space.

**Choose it when** you want a single list throughout; it is the linked-list form of insertion.

<!-- code: move_in_place -->

## The general form

*Split a linked list into groups by a test, keeping order, then recombine:*

- 86 Partition List: `val < x` / otherwise.
- 328 Odd Even Linked List: by position parity.
- 725 Split Linked List in Parts, 2095: by position ranges.
- 148 Sort List (merge sort): split in halves, merge.
- 75 Sort Colors on a list: three chains.

## Edge cases

- Empty list; all nodes in one group.
- Values equal to `x` (second group).
- The last node belongs to the first group (the stale-pointer case).

## Related problems

- 328 Odd Even Linked List, 75 Sort Colors, 21 Merge Two Sorted Lists, 148 Sort List.
