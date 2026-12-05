## The task

Rotate only the non-negative numbers to the left by `k` (cyclically), keeping every negative number in its place. Return the array.

## Background

**Rotate the list of non-negative numbers,** then put them back into their original positions in the new order.

## Approaches

### 1. Collect the non-negative numbers in order, rotate that list left by k mod its length, and write it back into the same positions

**Complexity.** O(n).

<!-- code: rotate_kept_values -->

## The general form

*Rotate only some positions: rotate the list of those values, then write back.*

- 3819 Rotate Non Negative Elements.
- 189 Rotate Array.

## Edge cases

- No non-negative numbers.

## Related problems

- 189.
