## The task

Count the subarrays whose bitwise AND equals their smallest number.

## Background

**Small input.** With at most 100 numbers, grow every subarray from its start, keeping the running AND and the running minimum.

## Approaches

### 1. From each start, grow the subarray keeping its running AND and minimum, and count it when they are equal

**Complexity.** O(n²).

<!-- code: running_and_and_min -->

## The general form

*Small input with a rule on each subarray: running values from each start.*

- 4111 Count Consistent Subarrays I.
- 2411 Smallest Subarrays With Maximum Bitwise OR.

## Edge cases

- Zeros (the AND and the minimum are both 0).

## Related problems

- 4112.
