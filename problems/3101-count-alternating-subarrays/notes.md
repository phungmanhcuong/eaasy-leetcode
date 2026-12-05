## The task

The array has 0s and 1s. A subarray is *alternating* if no two neighbours are equal. Count the alternating subarrays.

## Background

**Count the ones that end at each position.** If the alternating run ending at position `i` has length `L`, then exactly `L` alternating
subarrays end there (one for each start inside the run).

## Approaches

### 1. Keep the length of the alternating run that ends at the current number; every one of those starts gives an alternating subarray ending here

**Complexity.** O(n).

<!-- code: run_length -->

## The general form

*Count subarrays with a neighbour rule: add the length of the good run ending at each position.*

- 3101 Count Alternating Subarrays.
- 2348 Number of Zero-Filled Subarrays.

## Edge cases

- All equal (just single numbers).

## Related problems

- 2348.
