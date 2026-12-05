## The task

Count the numbers that have at least `k` numbers in the array strictly bigger than them.

## Background

**Sort, then binary search.** In the sorted array, the numbers bigger than `x` are everything after its last copy.

## Approaches

### 1. Sort the numbers; for each number, the count of strictly bigger ones is n minus the position after its last copy; count the numbers where that is at least k

**Complexity.** O(n log n).

<!-- code: count_bigger -->

## The general form

*"How many are bigger than me?": sort and binary search.*

- 3759 Count Elements With at Least K Greater Values.
- 1365 How Many Numbers Are Smaller Than the Current Number.

## Edge cases

- `k = 0` (every number counts).

## Related problems

- 1365.
