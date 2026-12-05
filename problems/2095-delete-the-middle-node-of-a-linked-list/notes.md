## The task

Delete the middle node of a linked list: the node at index `⌊n / 2⌋` (counting from 0).

## Background

**Fast and slow pointers**, as in [problem 876](../0876-middle-of-the-linked-list/README.md). The fast pointer moves two
steps for each step of the slow one. Starting the fast pointer two nodes ahead makes the slow pointer stop **just
before** the middle, which is where we need to be to unlink it.

## Approaches

### 1. Move a slow pointer one step and a fast pointer two steps, starting the fast one ahead, so the slow one stops just before the middle; unlink the middle

**Complexity.** O(n) time, O(1) space.

<!-- code: fast_slow -->

## The general form

See [problem 876](../0876-middle-of-the-linked-list/README.md): fast and slow pointers find the middle in one pass.

- 2095 Delete the Middle Node of a Linked List.
- 876 Middle of the Linked List.

## Edge cases

- One node (the list becomes empty).
- Two nodes.

## Related problems

- 876.
