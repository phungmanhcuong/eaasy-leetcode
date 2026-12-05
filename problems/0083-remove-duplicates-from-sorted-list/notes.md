## The task

In a sorted linked list, delete duplicate nodes so that each value appears once. Return the list.

## Background

Sorted order puts equal values next to each other, so a node is a duplicate exactly when its **predecessor**
holds the same value. The whole algorithm is one local test between neighbours.

Deleting from a singly linked list is done from the predecessor: `cur.next = cur.next.next` unlinks the
successor. The detail to get right is when to advance:

- after a deletion, **stay**: the new successor has not been compared yet (`1, 1, 1`);
- otherwise, move on.

Unlike problem 82, the first node of each run stays. So the head never changes, and no dummy node is needed.
Recognising when a dummy is unnecessary is as useful as knowing when it helps: it is needed when the first node
might be removed or replaced.

This is the linked-list counterpart of problem 26 (the array version, with read and write pointers). The list
version needs no copying: it re-links around the unwanted nodes.

## Approaches

### 1. Loop: bypass a successor with the same value

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion: clean the rest, then decide about the head

Clean the list after the head; if the cleaned rest begins with the head's value, the head is the surplus copy
and the rest is returned.

**Complexity.** Time O(n), stack depth n (at most 300).

**Choose it when** practising "solve the tail, then fix the head", the recursive pattern for most list problems
(21, 24, 82, 203, 206).

<!-- code: recursive -->

## The general form

See [problem 82](../0082-remove-duplicates-from-sorted-list-ii/README.md) for the run-by-run family. The general
node-removal loop for a singly linked list:

```text
cur = head (or a dummy when the head may go)
while cur.next exists:
    if cur.next should be removed:  cur.next = cur.next.next      # stay
    else:                           cur = cur.next
```

It solves 203 Remove Linked List Elements, 237-style deletions, 1171 and 2487 with the appropriate test.

## Edge cases

- Empty list; single node.
- A run of three or more equal values.
- A run at the tail.

## Related problems

- 82 Remove Duplicates from Sorted List II, 26 Remove Duplicates from Sorted Array, 203 Remove Linked List
  Elements.
