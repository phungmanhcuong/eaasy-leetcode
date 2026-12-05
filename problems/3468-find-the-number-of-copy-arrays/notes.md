## The task

Count arrays `copy` with the same differences between neighbours as `original`, where each `copy[i]` lies in `bounds[i]`.

## Background

**A copy is a shift.** Same differences means `copy[i] = original[i] + c` for one number `c`. Each position allows `c` from
`bounds[i][0] − original[i]` to `bounds[i][1] − original[i]`. Count the whole numbers in the overlap of all these ranges.

## Approaches

### 1. A copy keeps the same differences, so it is the original shifted by one amount c; each position limits c to a range; count the whole numbers in the overlap of all those ranges

**Complexity.** O(n).

<!-- code: shift_range -->

## The general form

*"Same differences" means "the same array shifted": turn every rule into a range for the shift and intersect them.*

- 3468 Find the Number of Copy Arrays.
- 2145 Count the Hidden Sequences.

## Edge cases

- Ranges that do not overlap (0).

## Related problems

- 2145.
