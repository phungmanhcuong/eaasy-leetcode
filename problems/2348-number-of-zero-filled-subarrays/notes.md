## The task

Count the subarrays made only of zeros.

## Background

**Count by end position.** If the current run of zeros has length `r`, then `r` all-zero subarrays end here. The total
can pass 32 bits.

## Approaches

### 1. Track the length of the current run of zeros; each zero ends that many all-zero subarrays

**Complexity.** O(n).

<!-- code: zero_runs -->

## The general form

See [problem 2110](../2110-number-of-smooth-descent-periods-of-a-stock/README.md): subarrays with a run property: add the
run length at every step.

- 2348 Number of Zero-Filled Subarrays.
- 2110 Number of Smooth Descent Periods of a Stock.

## Edge cases

- No zeros (0).

## Related problems

- 2110.
