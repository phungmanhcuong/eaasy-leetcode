## The task

Floors `bottom..top` are rented; some are special (relaxation floors). Return the longest run of consecutive floors with
no special floor.

## Background

**Sort the special floors and look at the gaps** between neighbours, plus the stretch below the first and above the last.

## Approaches

### 1. Sort the special floors; the answer is the biggest gap: below the first special floor, between two neighbours, or above the last

**Complexity.** O(n log n).

<!-- code: biggest_gap -->

## The general form

*Longest stretch without marked points: sort the marks, check the gaps and both ends.*

- 2274 Maximum Consecutive Floors Without Special Floors.
- 228 Summary Ranges.

## Edge cases

- Every floor special (0).

## Related problems

- 228.
