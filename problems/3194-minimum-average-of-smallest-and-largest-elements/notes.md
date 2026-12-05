## The task

Repeatedly remove the smallest and largest numbers and record their average. Return the smallest recorded average.

## Background

**Sort once.** The rounds pair the two ends of the sorted array, moving inwards.

## Approaches

### 1. Each round takes the smallest and largest remaining numbers; sort once and pair the two ends moving inwards; keep the smallest average

**Complexity.** O(n log n).

<!-- code: pair_ends -->

## The general form

*"Take the smallest and the largest" rounds: sort and use two pointers from the ends.*

- 3194 Minimum Average of Smallest and Largest Elements.
- 2465 Number of Distinct Averages.

## Edge cases

- Two numbers.

## Related problems

- 2465.
