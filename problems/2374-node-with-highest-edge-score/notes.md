## The task

Each node `i` has one edge to `edges[i]`. A node's *edge score* is the sum of the indexes of the nodes pointing to it.
Return the node with the highest score (the smallest index on ties).

## Background

**Add each index to its target.** Sums can pass 32 bits.

## Approaches

### 1. Each node i adds its own index to the score of the node it points to (64-bit sums); return the node with the highest score, the smallest index on ties

**Complexity.** O(n).

<!-- code: add_to_target -->

## The general form

*Totals per target: one pass adding into an array.*

- 2374 Node With Highest Edge Score.
- 997 Find the Town Judge.

## Edge cases

- Ties (the smaller index).

## Related problems

- 997.
