## The task

You may rearrange the array and lower any numbers. Afterwards the first number must be 1 and neighbours must
differ by at most 1. Return the largest possible maximum.

## Background

**Sort, then climb as fast as allowed.** In sorted order, the first value becomes 1, and each next value becomes
`min(itself, previous + 1)`: it cannot rise, and it cannot jump by more than 1. The last value is the maximum.

## Approaches

### 1. Sort; the first value becomes 1 and every next value becomes min(itself, previous + 1); the last value is the answer

**Complexity.** O(n log n).

<!-- code: sort_and_cap -->

## The general form

*Values that can only go down, with a neighbour rule: sort and cap each by the previous one.*

- 1846 Maximum Element After Decreasing and Rearranging.
- 1827 Minimum Operations to Make the Array Increasing.

## Edge cases

- Already `1, 2, 3, …`.
- Very large values.

## Related problems

- 1827.
