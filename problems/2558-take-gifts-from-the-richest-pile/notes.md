## The task

Each second, take the pile with the most gifts and leave behind the square root of its size (rounded down). After `k`
seconds, how many gifts are left in total?

## Background

**Always the largest pile:** a max-heap gives it in O(log n).

## Approaches

### 1. Each second take the largest pile (a max-heap) and leave its square root, rounded down; at the end add up the piles

**Complexity.** O(n + k log n).

<!-- code: root_of_largest -->

## The general form

*"Repeatedly shrink the biggest": a max-heap.*

- 2558 Take Gifts From the Richest Pile.
- 1962 Remove Stones to Minimize the Total.

## Edge cases

- Piles of 1 (they stay 1).

## Related problems

- 1962.
