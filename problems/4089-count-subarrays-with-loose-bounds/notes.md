## The task

Count the subarrays whose numbers all lie between `minK` and `maxK`.

## Background

**Count by the end.** If the last `run` numbers up to here are all in range, then exactly `run` good subarrays end here. Add them up.

## Approaches

### 1. Walk through the array counting how long the current run of in-range numbers is; every in-range number ends as many good subarrays as that run's length

**Complexity.** O(n).

<!-- code: runs_inside_bounds -->

## The general form

*"Every element passes a test": count subarrays inside runs of passing elements.*

- 4089 Count Subarrays With Loose Bounds.
- 795 Number of Subarrays with Bounded Maximum.

## Edge cases

- `minK > maxK` (nothing fits).

## Related problems

- 795, 2444.
