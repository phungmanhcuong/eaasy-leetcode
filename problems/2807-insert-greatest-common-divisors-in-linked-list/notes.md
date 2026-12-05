## The task

Between every two neighbouring nodes of a linked list, insert a node holding their greatest common divisor.

## Background

**Insert while walking.** At each node, put a new node between it and the next one. Then jump two steps, past the new node,
to the old next node.

## Approaches

### 1. Walk the list; between every two neighbours insert a new node holding their greatest common divisor

**Complexity.** O(n log V).

<!-- code: insert_between -->

## The general form

*Insert into a linked list while walking: link the new node in, then step past it.*

- 2807 Insert Greatest Common Divisors in Linked List.
- 2816 Double a Number Represented as a Linked List.

## Edge cases

- One node (nothing to insert).

## Related problems

- 2816.
