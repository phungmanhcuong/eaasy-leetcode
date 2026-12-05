## The task

Reverse the nodes of a linked list from position `left` to position `right` (1-based, inclusive) and return the
head. The follow-up asks for a single pass.

## Background

This is the "reverse a stretch and stitch it back" routine that problem 25 applied group after group; here it is
on its own. The list has three parts:

```text
head ... before -> [ first ... last ] -> after ...
                     reverse this
```

Only two links connect the stretch to the rest (`before.next` and `last.next`), so after reversing its inside
only those two need repair. A **dummy head** provides `before` when `left = 1`.

Two ways to do the reversal:

**Reverse, then reconnect.** Run the standard three-pointer loop over exactly `right − left + 1` nodes. When it
stops, `prev` is the new first node of the stretch and `cur` is the node after it: `before.next = prev`,
`first.next = cur`.

**Head insertion.** Keep the stretch connected at all times. Its original first node stays where it is and
becomes the tail; repeatedly take the node **after the tail** and insert it **right after `before`**:

```text
before -> 2 -> 3 -> 4 -> 5        tail = 2
before -> 3 -> 2 -> 4 -> 5        moved 3 to the front
before -> 4 -> 3 -> 2 -> 5        moved 4 to the front
```

Each move is four pointer assignments, and the list is valid after every move.

## Approaches

### 1. One pass: move each node to the front of the stretch

**Complexity.** `left − 1` steps to reach the stretch, `right − left` moves: one pass, O(n) time, O(1) space.

**Choose it when** asked this question; it answers the follow-up and never leaves the list in a broken state.

<!-- code: head_insertion -->

### 2. Reverse the stretch, then reconnect both ends

**Complexity.** Also one pass and O(1) space.

**Choose it when** you already know the standard reversal loop (206) by heart: it is that loop plus two
assignments.

<!-- code: reverse_then_reconnect -->

## The general form

See [problem 25](../0025-reverse-nodes-in-k-group/README.md): *reverse part of a linked list and stitch it back.*
Both techniques extend to every member of that family; head insertion is also how a list is built in reverse
order from a stream.

## Edge cases

- `left = 1` (the head changes).
- `right` is the last position (nothing follows the stretch).
- `left = right` (nothing changes).
- The whole list.

## Related problems

- 206 Reverse Linked List, 25 Reverse Nodes in k-Group, 24 Swap Nodes in Pairs, 234 Palindrome Linked List.
