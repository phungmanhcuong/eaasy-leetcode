## The task

Choose a set of values and delete every occurrence of them. Return the size of the smallest set that deletes
**at least half** of the array.

## Background

**Pick the most frequent values first.** Each chosen value removes as many elements as it occurs. To reach
half with as few values as possible, take the biggest counts first and stop as soon as half is gone.

**Why greedy works.** Replacing any chosen value by a more frequent one never removes fewer elements, so an
optimal set can always be made of the most frequent values.

**Related:** 1481 (fewest distinct values after removing k: remove the least frequent first), 347, 1636.

## Approaches

### 1. Count each value; remove values from the most frequent down until at least half the array is gone

**Complexity.** O(n log n) (or O(n) with counting by frequency).

<!-- code: most_frequent_first -->

## The general form

*Reach a target with as few groups as possible: take the biggest groups first.*

- 1338 Reduce Array Size to The Half.
- 1481 Least Number of Unique Integers after K Removals.
- 347 Top K Frequent Elements.

## Edge cases

- All elements equal (1).
- All elements different (half of n, rounded up).

## Related problems

- 1481, 347.
