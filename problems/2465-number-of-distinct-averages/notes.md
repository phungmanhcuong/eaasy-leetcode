## The task

Repeatedly remove the smallest and the largest number and write down their average. How many different averages appear?

## Background

**Sort once.** The pairs are then the two ends moving inwards: the first with the last, the second with the second-to-last.

**Compare sums, not averages.** Every average is a sum divided by 2, so different sums mean different averages, and we avoid
fractions.

## Approaches

### 1. Removing the smallest and largest each time pairs the sorted array's ends: i with n - 1 - i; count the different sums (same as different averages)

**Complexity.** O(n log n).

<!-- code: pair_ends -->

## The general form

*Repeated "take min and max": sort once and pair the ends.*

- 2465 Number of Distinct Averages.
- 1877 Minimize Maximum Pair Sum in Array.

## Edge cases

- Two numbers (one average).

## Related problems

- 1877.
