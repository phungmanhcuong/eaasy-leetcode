## The task

One operation takes the largest value (the first one if several) and lowers it to the next smaller value in the
array. Count the operations until all values are equal.

## Background

**Each number walks down the ladder of distinct values.** A number with `L` distinct values below it is lowered
`L` times (once to each smaller level) before it reaches the minimum. So sort and add up each number's level.

## Approaches

### 1. Sort; each number must step down once for every distinct smaller value, so add up the number of distinct values below each element

**Complexity.** O(n log n).

<!-- code: sorted_levels -->

## The general form

*Count how many steps each item takes, instead of simulating.*

- 1887 Reduction Operations to Make the Array Elements Equal.
- 1688 Count of Matches in Tournament.

## Edge cases

- All equal (0).

## Related problems

- 1688.
