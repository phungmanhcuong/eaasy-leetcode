## The task

Count the positions whose number is bigger than the average of all numbers after it. The last position never counts.

## Background

**Sum from the right.** Walk from the end keeping the sum of the numbers seen. To avoid fractions, compare `nums[i] · count > sum` instead of
`nums[i] > sum / count`.

## Approaches

### 1. Walk from the right keeping the sum of the numbers after i; nums[i] beats their average when nums[i] * count > sum (no division needed)

**Complexity.** O(n).

<!-- code: running_suffix_sum -->

## The general form

*Compare each item with a statistic of everything after it: sweep from the right.*

- 3833 Count Dominant Indices.
- 1299 Replace Elements with Greatest Element on Right Side.

## Edge cases

- One number (0).

## Related problems

- 1299.
