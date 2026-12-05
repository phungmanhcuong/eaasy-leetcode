## The task

You may add any whole number from `−k` to `k` to each element, once. Return the most different values the array can have.

## Background

**Greedy from small to large.** Sort the numbers. Give each one the smallest value in its range `[x − k, x + k]` that is above the last value
handed out. Taking the smallest free value leaves the most room for the numbers after it. If nothing in the range is free, the number has to
repeat some value and adds nothing new.

## Approaches

### 1. Sort; give each number the smallest value in its range [x - k, x + k] that is above the last value used; if none is left, it duplicates something and does not add a new value

**Complexity.** O(n log n).

<!-- code: smallest_free -->

## The general form

*Assign distinct points to intervals: sort and take the smallest free point each time.*

- 3397 Maximum Number of Distinct Elements After Operations.
- 945 Minimum Increment to Make Array Unique.

## Edge cases

- `k = 0` (just count the distinct values).

## Related problems

- 945.
