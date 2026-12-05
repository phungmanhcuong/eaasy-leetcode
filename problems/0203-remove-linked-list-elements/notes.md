## The task

Remove every node whose value equals `val` from a linked list and return the new head.

## Background

This is the plain **node-removal loop** for singly linked lists, sketched in problem 83:

```text
prev = dummy (in front of the head)
while prev.next exists:
    if prev.next must go:  prev.next = prev.next.next        # stay
    else:                  prev = prev.next
```

Three facts make it up:

- **Removal is done from the predecessor.** A singly linked node cannot unlink itself; the node before it must
  be re-pointed.
- **The head has no predecessor**, and here the head (or several nodes at the front, or all nodes) may have to
  go. A **dummy node** gives every real node a predecessor, so one loop handles all positions, and the result is
  `dummy.next`. (Problem 83 needed no dummy because the first node of a run always stayed.)
- **After a removal, do not advance.** The node that moved up behind `prev` has not been examined; with
  consecutive matches (`5, 5, 5`) advancing would skip one.

It is the linked-list twin of problem 27 (remove element from an array): there kept values were copied forward;
here unwanted nodes are bypassed and nothing is copied.

## Approaches

### 1. Loop with a dummy head

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion: clean the rest, then decide about the head

"The cleaned list is the cleaned rest, with the head in front unless the head must go." The pattern "solve the
tail, then fix the head" used in problems 21, 24 and 83.

**Complexity.** O(n) time, O(n) stack (up to 10⁴ nodes: fine in Java, near Python's default recursion limit).

**Choose it when** the list is short and brevity is wanted.

<!-- code: recursive -->

## The general form

*Remove the nodes that fail a test:* the loop above with another test.

- 203 Remove Linked List Elements (`val == target`).
- 83 / 82 Remove Duplicates from Sorted List (compare with the neighbour / with the whole run).
- 19 Remove Nth Node From End, 2095 Delete the Middle Node (position found by two pointers).
- 237 Delete Node in a Linked List (no access to the predecessor: copy the successor's value instead).
- 1171 Remove Zero Sum Consecutive Nodes, 2487 Remove Nodes From Linked List: the test depends on prefix sums or
  on later nodes.

## Edge cases

- Empty list.
- The head, or several leading nodes, removed.
- All nodes removed.
- Consecutive matches; a match at the tail.

## Related problems

- 27 Remove Element, 83 Remove Duplicates from Sorted List, 237 Delete Node in a Linked List,
  19 Remove Nth Node From End of List.
