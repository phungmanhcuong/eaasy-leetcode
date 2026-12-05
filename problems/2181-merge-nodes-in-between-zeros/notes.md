## The task

A linked list starts and ends with 0, with more zeros in between (never two in a row). Replace each stretch between two
zeros by one node holding its sum, and drop the zeros.

## Background

**One walk.** Add up values; each 0 (after the first) closes a stretch and becomes a new node with the sum.

## Approaches

### 1. Walk the list adding values; at each 0 after the first, write the sum into a new node and start again

**Complexity.** O(n).

<!-- code: sum_between_zeros -->

## The general form

*Build a new list while walking the old one, using a dummy head.*

- 2181 Merge Nodes in Between Zeros.
- 2. Add Two Numbers.

## Edge cases

- Stretches of one node.

## Related problems

- 2.
