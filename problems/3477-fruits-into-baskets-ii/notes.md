## The task

Go through the fruits in order. Each goes into the leftmost unused basket that can hold it. Return how many fruits get no basket.

## Background

**Just simulate.** There are at most 100 fruits and baskets, so scanning the baskets for each fruit is fast enough. For big inputs, see
[problem 3479](../3479-fruits-into-baskets-iii/README.md).

## Approaches

### 1. For each fruit in order, scan the baskets from the left and use the first unused one that is big enough; count the fruits that find none

**Complexity.** O(n²).

<!-- code: first_fit -->

## The general form

*"Leftmost slot that fits": scan for small inputs, a segment tree for big ones.*

- 3477 Fruits Into Baskets II.
- 3479 Fruits Into Baskets III.

## Edge cases

- Every fruit too big.

## Related problems

- 3479.
