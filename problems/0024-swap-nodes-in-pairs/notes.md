## The task

Swap every two neighbouring nodes of a linked list and return the new head. Nodes must be re-linked; changing the
stored values is not allowed. A last node without a partner stays where it is.

## Background

**Pointer rewiring.** Changing the order of nodes in a linked list means changing `next` pointers, and the danger
is always the same: overwrite a pointer and the nodes behind it are lost. The safe routine:

1. **Draw** the links before and after.
2. **Name** every node that takes part (`prev`, `first`, `second`), so each stays reachable through a variable.
3. **Assign** the links; with all nodes named, the order of assignments no longer matters.

```text
before:  prev -> first -> second -> rest
after:   prev -> second -> first -> rest
```

Three links change: `prev.next`, `second.next`, `first.next`. The node *before* the pair takes part, which is why a
dummy head is used: the first pair then has a predecessor like every other pair.

## Approaches

### 1. Loop, rewire two nodes at a time

`prev` starts at the dummy. While two nodes follow it, swap them and move `prev` to the end of the swapped pair.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion: swap the first pair, recurse on the rest

The swapped list is: the second node, then the first node, then the swapped rest.

**Complexity.** Time O(n), stack depth n/2.

**Choose it when** the list is short; the code is the definition.

<!-- code: recursive -->

## The general form

*Reverse a linked list in groups:* this problem is the case k = 2 of **25 Reverse Nodes in k-Group**. The frame is
identical (a `prev` in front of the group, connect the reversed group back on both sides); only "swap two"
becomes "reverse k". Other members: 92 Reverse Linked List II (one group at a given position), 2074 (groups of
growing size), 143 Reorder List (split, reverse the second half, interleave).

## Edge cases

- Empty list; one node.
- Odd length: the last node stays.

## Related problems

- 25 Reverse Nodes in k-Group, 206 Reverse Linked List, 92 Reverse Linked List II, 143 Reorder List.
