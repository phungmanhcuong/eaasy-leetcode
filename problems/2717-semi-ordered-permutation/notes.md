## The task

A permutation is *semi-ordered* if it starts with 1 and ends with `n`. One operation swaps two neighbours. Return the fewest
swaps to make it semi-ordered.

## Background

**Count steps.** Moving 1 to the front takes as many swaps as its index; moving `n` to the back takes as many as its
distance from the end. If 1 starts to the right of `n`, they must pass each other, and that one swap moves both at once,
so subtract 1.

## Approaches

### 1. Swapping neighbours moves a number one step; 1 must walk to the front and n to the back; if 1 starts after n, their paths cross and one swap does double duty

**Complexity.** O(n).

<!-- code: move_ends -->

## The general form

*Neighbour swaps: count distances, and watch for items that cross.*

- 2717 Semi-Ordered Permutation.
- 2340 Minimum Adjacent Swaps to Make a Valid Array.

## Edge cases

- Already semi-ordered (0).

## Related problems

- 2340.
