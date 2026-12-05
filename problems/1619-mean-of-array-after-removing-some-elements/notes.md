## The task

Remove the smallest 5% and the largest 5% of the numbers, then return the average of the rest.

## Background

**Sort and cut both ends.** The length is always a multiple of 20, so 5% is exactly `n / 20` numbers from
each end. Average what is left.

## Approaches

### 1. Sort, drop the smallest and largest 5% (n / 20 numbers from each end), and average the rest

**Complexity.** O(n log n).

<!-- code: trim_five_percent -->

## The general form

*Averages without extreme values: sort, trim, average.*

- 1619 Mean of Array After Removing Some Elements.
- 1491 Average Salary Excluding the Minimum and Maximum Salary.

## Edge cases

- Many equal values at the ends.

## Related problems

- 1491.
