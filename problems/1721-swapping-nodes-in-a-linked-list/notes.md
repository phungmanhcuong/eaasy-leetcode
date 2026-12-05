## The task

Swap the values of the `k`-th node from the start and the `k`-th node from the end of a linked list.

## Background

**Find the `k`-th node from the end in one pass.** First walk `k − 1` steps to the `k`-th node from the start.
Then start a second pointer at the head and move both together until the first one reaches the last node. The
second pointer is then `k − 1` nodes before the end: the `k`-th from the end.

Swapping the **values** is enough here (no need to relink nodes).

## Approaches

### 1. Walk to the k-th node; then move a second pointer from the head together with a runner until the runner reaches the end, which lands it on the k-th node from the end; swap the two values

**Complexity.** O(n) time, O(1) space.

<!-- code: find_both_and_swap -->

## The general form

*The k-th node from the end: two pointers k − 1 apart.*

- 1721 Swapping Nodes in a Linked List.
- 19 Remove Nth Node From End of List.

## Edge cases

- One node.
- The two nodes are the same node (the middle).

## Related problems

- 19.
