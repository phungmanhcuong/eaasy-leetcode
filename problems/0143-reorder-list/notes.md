## The task

Reorder a linked list `L0 → L1 → … → Ln` in place into `L0 → Ln → L1 → Ln−1 → L2 → …`. Node values may not be
changed; only the links.

## Background

The new order takes alternately from the front and from the **back**. A singly linked list cannot be read from
the back, so the problem is solved by **composing three standard list routines**, each seen before:

1. **Find the middle** with slow and fast pointers (problem 109, 876).
2. **Reverse** the second half (problem 92, 206). Its nodes now come in the order `Ln, Ln−1, …`.
3. **Weave** the two halves together, one node from each in turn (a merge without comparisons, problem 21).

Recognising a problem as a pipeline of known steps, and then getting the *seams* right, is the skill tested. The
seams:

- **Where slow stops.** With the loop condition `fast.next and fast.next.next`, `slow` ends at the last node of
  the first half; the first half gets the extra node when the length is odd. That is what the weave needs: the
  first half is never shorter than the second.
- **Cutting.** `slow.next = null` separates the halves. Without it the last node of the woven list keeps an old
  link and the list ends in a cycle.
- **The weave loop** runs while the *second* half has nodes; a leftover node of the first half is already in
  place at the end.

An array of node references gives random access and makes the task a two-index walk from both ends, at the cost
of O(n) memory.

## Approaches

### 1. Find the middle, reverse the second half, weave the halves

**Complexity.** Three linear passes: O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: middle_reverse_merge -->

### 2. Put the nodes in an array, relink from both ends

**Complexity.** O(n) time, O(n) space.

**Choose it when** simplicity is worth the memory; note the final `next = null` on the node where the indices
meet.

<!-- code: array_of_nodes -->

## The general form

*Problems that need the back of a singly linked list: split at the middle and reverse the second half.*

- 143 Reorder List: weave.
- 234 Palindrome Linked List: compare the halves (then reverse back to restore the list).
- 2130 Maximum Twin Sum of a Linked List: add the pairs.
- 148 Sort List: split at the middle, sort both, merge (no reversal).
- 2095 Delete the Middle Node: the middle-finding step alone.

## Edge cases

- One or two nodes (nothing changes).
- Odd length: the middle node ends up last.
- The cut between the halves (no cycle may remain).

## Related problems

- 206 Reverse Linked List, 876 Middle of the Linked List, 234 Palindrome Linked List, 21 Merge Two Sorted Lists.
