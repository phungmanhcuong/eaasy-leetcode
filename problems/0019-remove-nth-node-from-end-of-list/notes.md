## The task

Remove the n-th node counted from the end of a singly linked list and return the head. `n` is always valid. The
follow-up asks for a single pass.

## Background

A singly linked list can only be walked forwards and does not know its length, so "n-th from the end" cannot be
addressed directly. Three ways around that, one per approach:

1. **A fixed gap between two pointers.** Send one pointer `n` nodes ahead and then move both together. When the
   front pointer reaches the end, the back pointer is `n` behind it: a distance measured from the end, found in
   one pass and O(1) memory. The same idea with a speed ratio instead of a gap finds the middle (876) and detects
   cycles (141).
2. **Measure first.** One pass for the length turns "n-th from the end" into "(L − n)-th from the start".
3. **Let recursion count backwards.** The return path of a recursion visits the nodes from last to first.

To remove a node, a singly linked list needs the node **before** it. That makes the head a special case (it has
no predecessor) unless a **dummy node** is put in front; then every node has one.

## Approaches

### 1. One pass, two pointers n apart

Start both pointers at the dummy. Advance `fast` by `n`, then advance both until `fast` is the last node. `slow`
is now just before the target: unlink it.

**Why the positions are right.** `fast` ends at the last node, `n` links ahead of `slow`; the node after `slow` is
therefore the n-th from the end.

**Complexity.** Time O(L), one pass; space O(1).

**Choose it when** asked this question; it answers the follow-up.

<!-- code: one_pass_gap -->

### 2. Two passes: count, then remove

**Complexity.** Time O(L) with two passes, space O(1). In practice as fast as approach 1: both do about 2L pointer
moves.

**Choose it when** the length is needed anyway, or for the plainest possible code.

<!-- code: two_pass_length -->

### 3. Recursion, count on the way back

Recurse to the end; on the way back count nodes. The node whose count equals `n` is skipped by returning its
successor to its caller.

**Complexity.** Time O(L), space O(L) for the call stack.

**Choose it when** practising "work on the way back" (the same shape reverses a list or compares it with its
mirror). Not for very long lists.

<!-- code: recursive -->

## The general form

*Reach a position defined relative to the end or to the length of a list, in one pass:*

| Wanted | Pointers |
|---|---|
| n-th from the end (19) | gap of n |
| the middle (876) | speeds 1 and 2 |
| is there a cycle, where does it start (141, 142) | speeds 1 and 2, then a restart |
| rotate by k (61) | gap of k mod L |
| the meeting point of two lists (160) | switch lists at the end to cancel the length difference |

## Edge cases

- Removing the head (n equals the length).
- Removing the last node (n = 1).
- A list of one node: the result is empty.

## Related problems

- 876 Middle of the Linked List, 141 Linked List Cycle, 61 Rotate List, 2095 Delete the Middle Node,
  203 Remove Linked List Elements.
