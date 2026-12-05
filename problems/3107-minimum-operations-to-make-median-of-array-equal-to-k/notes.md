## The task

One operation adds or subtracts 1 from a number. Return the fewest operations to make the median equal to `k` (for even length, the median
is the larger middle number).

## Background

**Sort, then fix one side.** The median sits at index `n / 2`.

- If it is below `k`: raise it to `k`. Numbers after it that are still below `k` must also be raised, or they would become the median.
- If it is above `k`: lower it, and also every number before it that is still above `k`.

Only one of the two cases happens.

## Approaches

### 1. Sort; the median is the middle number (the upper one for even length); if it is below k, raise it and every bigger-index number still below k; if above, lower it and every smaller-index number still above k

**Complexity.** O(n log n).

<!-- code: fix_median_side -->

## The general form

*"Make the k-th smallest equal X": sort, change it, and push neighbours that would cross it.*

- 3107 Minimum Operations to Make Median of Array Equal to K.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- The median is already `k` (0).

## Related problems

- 462.
