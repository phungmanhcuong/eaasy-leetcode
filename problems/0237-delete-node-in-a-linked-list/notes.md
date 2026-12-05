## The task

Delete a node from a singly linked list, given **only that node** (not the head). The node is guaranteed not to
be the last one. Afterwards the list must hold the same values in the same order, minus the given one.

## Background

**The normal way is unavailable.** Removing a node from a singly linked list means re-pointing its
**predecessor** (problem 203), and the predecessor cannot be reached: there are no back links and no head.

**Change what "delete" means.** The requirement is about the *sequence of values* seen from the head, not about
which node object disappears. So:

```text
before:   … → [node: 5] → [next: 1] → 9
copy:     … → [node: 1] → [next: 1] → 9        node takes its successor's value
unlink:   … → [node: 1] ────────────→ 9        the successor is removed instead
```

The given node *becomes* its successor, and the successor is the node that is physically removed, which is
possible because its predecessor (the given node) is in hand. Two assignments, O(1).

This is why the node must not be the tail: there is no successor to impersonate, and no way to tell the
predecessor that the list now ends earlier.

**What the trick costs.** It changes the identity of nodes: anyone holding a reference to the old successor now
holds a node that is no longer in the list, and the given node object survives with another value. For plain
values that is invisible; for nodes that are referenced elsewhere (an LRU cache's map from keys to nodes, problem
146) it would be a bug. That is a real reason why such structures use **doubly** linked lists: with a `prev`
pointer any node can be unlinked in O(1) honestly.

**How the tests are written.** The case gives the list and the value of the node to delete; an adapter builds
the list, finds that node, calls `deleteNode(node)` and returns the list read from the original head.

## Approaches

### 1. Copy the next node's value, then unlink the next node

**Complexity.** O(1) time and space.

**Choose it when** asked this question.

<!-- code: copy_next -->

### 2. Shift every later value one node forward, drop the last node

Move all following values up by one position and cut off the final node. It reaches the same list with O(n)
writes; shown because it is what people tend to write first, and to make clear that approach 1 is the same idea
applied once.

**Complexity.** O(n) time.

<!-- code: shift_all -->

## The general form

*Work around a missing pointer by moving data instead of nodes:*

- 237 Delete Node in a Linked List.
- Deleting from an array-backed set in O(1): overwrite the slot with the last element (27, 380).
- Heap deletion: move the last element into the hole, then restore the heap order.
- When identities matter, add the missing pointer instead: doubly linked lists (146, 460, 432).

## Edge cases

- The node is the head of the list.
- The node is the one before the tail (after the copy, its `next` becomes null).
- The tail itself is excluded by the problem.

## Related problems

- 203 Remove Linked List Elements, 19 Remove Nth Node From End of List, 146 LRU Cache, 380 Insert Delete
  GetRandom O(1).
