## The task

Return the middle node of a singly linked list; with an even number of nodes, the **second** of the two middle
nodes.

## Background

**Slow and fast pointers.** Move one pointer by one node and another by two. When the fast pointer has reached
the end, the slow one has covered half the distance: it is at the middle. One pass, no counting, O(1) memory.

**Which middle?** The loop condition decides.

| Loop condition | Even length: slow stops at |
|---|---|
| `fast != null && fast.next != null` | the **second** middle (index n/2): what this problem asks |
| `fast.next != null && fast.next.next != null` | the **first** middle (index n/2 − 1) |

The first middle is the one needed when the list is to be **split into two halves** (the node *before* the
second half must be known to cut the link): merge sort on lists (148), reorder list (143), palindrome check
(234).

**Why not just count?** Counting and walking `n / 2` steps is equally O(n) and perfectly acceptable; the
two-pointer form works in a single pass, which matters for streams, and it is the entry point to the technique
used for cycle detection (141, 142), finding the k-th node from the end (19: two pointers a fixed distance
apart) and the start of a cycle.

## Approaches

### 1. One pointer moves one step, the other two; when the fast one runs out, the slow one is in the middle

**Complexity.** O(n) time, O(1) space, one pass.

**Choose it when** asked this question.

<!-- code: slow_fast_pointers -->

### 2. Count the nodes, then walk n / 2 steps

**Complexity.** O(n) time, O(1) space, two passes.

<!-- code: count_then_walk -->

## The general form

*Two pointers moving at different speeds or with a fixed gap on a linked list:*

- 876 Middle of the Linked List.
- 141 / 142 Linked List Cycle I / II (the fast pointer laps the slow one).
- 19 Remove Nth Node From End of List (a gap of n).
- 234 Palindrome Linked List, 143 Reorder List, 148 Sort List (split at the middle).
- 2095 Delete the Middle Node of a Linked List.

## Edge cases

- One node (it is the middle).
- Two nodes (the second).
- Even and odd lengths.

## Related problems

- 141 Linked List Cycle, 19 Remove Nth Node From End of List, 234, 2095.
