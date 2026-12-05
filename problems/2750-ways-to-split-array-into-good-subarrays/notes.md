## The task

The array has only 0s and 1s. Count the ways to cut it into pieces where every piece has exactly one 1, modulo 10⁹ + 7.

## Background

**One cut between each two neighbouring 1s.** If two 1s are at indexes `a` and `b`, the cut between them can go in any of
`b − a` places. The choices are independent, so multiply them. With no 1 at all, there is no way.

## Approaches

### 1. Each piece needs exactly one 1; the cut between two neighbouring 1s can go in any of (distance between them) places; multiply those counts

**Complexity.** O(n).

<!-- code: gaps_between_ones -->

## The general form

*Independent choices between markers: multiply the number of options.*

- 2750 Ways to Split Array Into Good Subarrays.
- 2147 Number of Ways to Divide a Long Corridor.

## Edge cases

- No 1 (0).
- A single 1 (1).

## Related problems

- 2147.
