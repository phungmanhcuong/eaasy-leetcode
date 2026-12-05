## The task

Split the ranges into two groups (a group may be empty) so that any two overlapping ranges are in the same group. Count the
ways, modulo 10⁹ + 7.

## Background

**Overlaps chain together.** If A overlaps B and B overlaps C, all three must share a group. So merge the ranges into
blocks of connected ranges (sorted by start, like [problem 56](../0056-merge-intervals/README.md)).

**Each block chooses freely** between the two groups: `2^(number of blocks)` ways.

## Approaches

### 1. Overlapping ranges must go to the same group, so merge them into connected blocks; each block picks one of the two groups on its own: 2^(number of blocks)

**Complexity.** O(n log n).

<!-- code: count_groups -->

## The general form

See [problem 56](../0056-merge-intervals/README.md): merge overlapping intervals; independent blocks multiply.

- 2580 Count Ways to Group Overlapping Ranges.
- 56 Merge Intervals.

## Edge cases

- Ranges that only touch at an end (they overlap).

## Related problems

- 56.
