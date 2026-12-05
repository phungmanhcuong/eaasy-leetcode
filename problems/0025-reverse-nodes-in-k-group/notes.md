## The task

Reverse the nodes of a linked list `k` at a time and return the new head. A final group with fewer than `k` nodes
keeps its order. Values may not be changed, only links; the follow-up asks for O(1) extra memory.

## Background

The problem combines three small routines, each worth knowing on its own:

1. **Look ahead k nodes** to find out whether a full group exists (a partial group must stay untouched, so this
   has to be known *before* any link is changed).
2. **Reverse a stretch of a list.** The standard loop keeps three pointers and turns one link per step:

   ```text
   next = cur.next;  cur.next = prev;  prev = cur;  cur = next
   ```

   The useful trick: start with `prev` = *the node after the stretch* instead of `null`. Then the first node of
   the stretch, which becomes its tail, is already linked to the rest of the list when the loop ends.
3. **Reconnect on the left.** The node in front of the group (`groupPrev`, a dummy for the first group) must point
   to the group's new head, which is the old k-th node.

Keeping these three apart, with a named variable for every boundary node (`groupPrev`, `kth`, `groupNext`), is what
makes the code checkable.

## Approaches

### 1. Loop: check k nodes, reverse the group, reconnect

Repeat: walk `k` steps from `groupPrev` to find `kth` (stop when the list ends first); reverse from the group's
first node up to `groupNext`; hook the group in; move `groupPrev` to the group's new tail.

**Complexity.** Every node is visited twice (look-ahead and reversal): O(n) time, O(1) space.

**Choose it when** asked this question; it meets the follow-up.

> [!NOTE]
> Python: `cur.next, prev, cur = prev, cur, cur.next` evaluates the whole right side first, so it is the
> four-line Java sequence in one statement. The order of the targets matters: `cur.next` must be assigned before
> `cur` changes.

<!-- code: iterative -->

### 2. Recursion: reverse the first group, recurse on the rest

If `k` nodes exist, first process the rest of the list recursively, then reverse the first `k` nodes *onto* that
result (`prev` starts as the processed rest).

**Complexity.** O(n) time; the stack holds one frame per group, n / k.

**Choose it when** the shorter code is worth the stack; not O(1) memory.

<!-- code: recursive -->

## The general form

*Reverse part of a linked list and stitch it back:* the frame `before → [stretch] → after` with the "start `prev`
at `after`" trick solves:

- 206 Reverse Linked List: the stretch is everything, `after` is null.
- 92 Reverse Linked List II: one stretch from position `left` to `right`.
- 24 Swap Nodes in Pairs: k = 2.
- 2074 Reverse Nodes in Even Length Groups: group sizes 1, 2, 3, …
- 234 Palindrome Linked List, 143 Reorder List: reverse the second half.

## Edge cases

- `k = 1`: nothing changes.
- `k` equal to the length: the whole list is reversed.
- A remainder shorter than `k` at the end (also a remainder of `k − 1` nodes).

## Related problems

- 24 Swap Nodes in Pairs, 206 Reverse Linked List, 92 Reverse Linked List II, 61 Rotate List.
