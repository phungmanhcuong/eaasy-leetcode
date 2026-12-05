## The task

Sort the numbers by their digit sum (ties: the smaller number first). Each swap exchanges two numbers. Return the fewest swaps. The numbers are all
different.

## Background

**The target order is fixed.** Sorting tells us which number belongs at each spot.

**Count cycles.** Follow "the number that belongs here currently sits there" from spot to spot; this splits the spots into cycles. A cycle of
length `L` needs `L − 1` swaps, so the total is `n − (number of cycles)`.

## Approaches

### 1. Find where each number must end up (sorted by digit sum, then by value); the fewest swaps is n minus the number of cycles in that rearrangement

**Complexity.** O(n log n).

<!-- code: count_cycles -->

## The general form

*Fewest swaps to reach a known order: n minus the number of cycles.*

- 3551 Minimum Swaps to Sort by Digit Sum.
- 2471 Minimum Number of Operations to Sort a Binary Tree by Level.

## Edge cases

- Already in order (0).

## Related problems

- 2471.
