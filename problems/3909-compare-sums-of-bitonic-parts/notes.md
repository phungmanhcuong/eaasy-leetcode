## The task

The array rises to one peak and then falls. Compare the sum from the start to the peak with the sum from the peak to the end (the peak counts in both).
Return 0 if the first is bigger, 1 if the second is, −1 if they are equal.

## Background

**The peak is the largest number.** Find it, add up both sides, compare. Sums can pass 2³¹, so use 64-bit integers.

## Approaches

### 1. Find the peak (the largest number), add the numbers up to it and from it, and compare the two sums

**Complexity.** O(n).

<!-- code: sum_both_sides -->

## The general form

*Mountain arrays: the peak splits the work into two simple sides.*

- 3909 Compare Sums of Bitonic Parts.
- 852 Peak Index in a Mountain Array.

## Edge cases

- Equal sums (−1).

## Related problems

- 852.
