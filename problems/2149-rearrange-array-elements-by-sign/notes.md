## The task

The array has as many positive as negative numbers. Rearrange it so signs alternate, starting with a positive, and the
positives (and the negatives) keep their original order.

## Background

**Two write positions.** Positives go to places 0, 2, 4, …; negatives to 1, 3, 5, …. Reading the array once in order
keeps the original order within each sign.

## Approaches

### 1. Write positive numbers to the even places and negative numbers to the odd places, each in their original order

**Complexity.** O(n).

<!-- code: two_pointers -->

## The general form

*Interleave two groups and keep their order: one write position per group.*

- 2149 Rearrange Array Elements by Sign.
- 922 Sort Array By Parity II.

## Edge cases

- Two numbers.

## Related problems

- 922.
